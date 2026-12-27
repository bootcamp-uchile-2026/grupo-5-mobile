package cl.bootcamp.leeconnos.data.repositorio

import android.util.Log
import cl.bootcamp.leeconnos.data.api.LeeconnosApi
import cl.bootcamp.leeconnos.data.api.dto.AgregarCarritoRequest
import cl.bootcamp.leeconnos.data.api.dto.ApiErrorDto
import cl.bootcamp.leeconnos.data.api.dto.CarritoDto
import cl.bootcamp.leeconnos.data.api.dto.FiltrosDto
import cl.bootcamp.leeconnos.data.api.dto.LibroDto
import cl.bootcamp.leeconnos.data.api.dto.LibrosPaginadosDto
import cl.bootcamp.leeconnos.data.api.dto.ModificarCantidadRequest
import cl.bootcamp.leeconnos.data.api.dto.RecomendacionDto
import cl.bootcamp.leeconnos.data.api.dto.ResenasPaginadasDto
import cl.bootcamp.leeconnos.data.local.database.GeneroDao
import cl.bootcamp.leeconnos.data.local.database.GeneroEntity
import cl.bootcamp.leeconnos.data.local.database.LibroDao
import cl.bootcamp.leeconnos.data.local.database.LibroEntity
import cl.bootcamp.leeconnos.data.mapeadores.toDataClass
import cl.bootcamp.leeconnos.data.mapeadores.toEntity
import cl.bootcamp.leeconnos.data.modelos.FiltrosCatalogo
import cl.bootcamp.leeconnos.data.modelos.Libro
import com.google.gson.Gson
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.withContext
import retrofit2.Response

enum class OperacionCantidad { SUMAR, RESTAR }

class LibroRepository(
    private val api: LeeconnosApi,
    private val libroDao: LibroDao,
    private val generoDao: GeneroDao
) {

    val deseados: Flow<List<Libro>> = libroDao.obtenerDeseados()
        .map { lista -> lista.map { it.toDataClass() } }

    suspend fun toggleDeseado(libro: Libro): Boolean {
        val existente = libroDao.obtenerPorId(libro.id)
        return if (existente == null) {
            libroDao.insertarOActualizar(libro.toEntity(enDeseados = true, enCarrito = false))
            true
        } else {
            val nuevoEstado = !existente.enDeseados
            libroDao.actualizarEstadoDeseado(libro.id, nuevoEstado)
            if (!nuevoEstado) {
                libroDao.limpiarHuerfanos()
            }
            nuevoEstado
        }
    }

    val carrito: Flow<List<Libro>> = libroDao.obtenerCarrito()
        .map { lista -> lista.map { it.toDataClass() } }

    val generosPrincipales: Flow<List<GeneroEntity>> = generoDao.obtenerGeneros()

    //Sincroniza al entrar al carrito por si hay diferencia con el servidor
    suspend fun sincronizarCarrito(): Result<Unit> {

        return withContext(Dispatchers.IO) {

            try {
                //Intento de obtener datos de carrito del servidor
                val response = api.getCarrito()

                if (response.isSuccessful && response.body() != null) {
                    //Respuesta OK actualizamos local
                    sincronizarCarritoLocal(response.body()!!)
                    Result.success(Unit)

                } else {
                    //Respuesta fallida del servidor mostramos error
                    val mensajeError = extraerMensajeError(response)
                    Result.failure(Exception("Error al sincronizar carrito: $mensajeError"))
                }

            } catch (e: Exception) {
                Result.failure(Exception("Sin conexión a internet"))
            }
        }
    }

    suspend fun agregarAlCarrito(libro: Libro, cantidad: Int = 1): Result<Unit> {

        return withContext(Dispatchers.IO) {

            //Se guarda el estado anterior por si hay que recular al fallar la conexión con el servidor
            val estadoAnterior = libroDao.obtenerPorId(libro.id)

            try {

                //Actualizar carrito local
                if (estadoAnterior == null) {

                    libroDao.insertarOActualizar(
                        libro.toEntity(enDeseados = false, enCarrito = true).copy(cantidadCarrito = cantidad)
                    )

                } else {

                    val nuevaCantidad = if (estadoAnterior.enCarrito) estadoAnterior.cantidadCarrito + cantidad else cantidad
                    libroDao.actualizarEstadoCarrito(
                        libroId = libro.id,
                        enCarrito = true,
                        cantidad = nuevaCantidad
                    )
                }

                //Se arma el request para la consulta
                val request = AgregarCarritoRequest(
                    libroId = libro.id,
                    cantidad = cantidad
                )
                //Intento de hacer el cambio en el servidor
                val response = api.agregarAlCarrito(request)


                if (response.isSuccessful && response.body() != null) {
                    //Respuesta OK se sincroniza nuevamente el local por si hay cambios en precio o stock
                    sincronizarCarritoLocal(response.body()!!)
                    Result.success(Unit)

                } else {
                    //Respuesta fallida del servidor se vuelve al estado anterior (local también)
                    revertirCambioCarrito(estadoAnterior = estadoAnterior, libroId = libro.id)
                    val mensajeError = extraerMensajeError(response)
                    Result.failure(Exception(mensajeError))
                }

            } catch (e: Exception) {

                revertirCambioCarrito(estadoAnterior = estadoAnterior, libroId = libro.id)
                Result.failure(Exception("Verifica tu conexión a internet"))
            }
        }
    }

    suspend fun modificarCantidadCarrito(libroId: String, operacion: OperacionCantidad): Result<Unit> {

        return withContext(Dispatchers.IO) {

            val estadoAnterior = libroDao.obtenerPorId(libroId) ?: return@withContext Result.failure(Exception("Libro no encontrado"))

            val nuevaCantidad = when (operacion) {
                OperacionCantidad.SUMAR -> estadoAnterior.cantidadCarrito + 1
                OperacionCantidad.RESTAR -> estadoAnterior.cantidadCarrito - 1
            }

            try {

                if (nuevaCantidad > 0) {
                    libroDao.actualizarCantidadCarrito(libroId = libroId, cantidad = nuevaCantidad)

                } else {
                    libroDao.actualizarEstadoCarrito(libroId = libroId, enCarrito = false, cantidad = 0)
                    libroDao.limpiarHuerfanos()
                }

                val response = if (nuevaCantidad > 0) {
                    api.modificarCantidadCarrito(libroId = libroId, request = ModificarCantidadRequest(nuevaCantidad))

                } else {
                    api.eliminarDelCarrito(libroId)
                }

                if (response.isSuccessful && response.body() != null) {
                    sincronizarCarritoLocal(response.body()!!)
                    Result.success(Unit)

                } else {
                    revertirCambioCarrito(estadoAnterior = estadoAnterior, libroId = libroId)
                    val mensajeError = extraerMensajeError(response)
                    Result.failure(Exception(mensajeError))
                }

            } catch (e: Exception) {
                revertirCambioCarrito(estadoAnterior = estadoAnterior, libroId = libroId)
                Result.failure(Exception("Verifica tu conexión a internet"))
            }
        }
    }

    suspend fun eliminarDelCarrito(libroId: String): Result<Unit> {

        return withContext(Dispatchers.IO) {

            val estadoAnterior = libroDao.obtenerPorId(libroId) ?: return@withContext Result.failure(Exception("Libro no encontrado"))

            try {

                libroDao.actualizarEstadoCarrito(libroId = libroId, enCarrito = false, cantidad = 0)
                libroDao.limpiarHuerfanos()

                val response = api.eliminarDelCarrito(libroId)

                if (response.isSuccessful && response.body() != null) {
                    sincronizarCarritoLocal(response.body()!!)
                    Result.success(Unit)

                } else {
                    revertirCambioCarrito(estadoAnterior, libroId)
                    val mensajeError = extraerMensajeError(response)
                    Result.failure(Exception(mensajeError))
                }

            } catch (e: Exception) {
                revertirCambioCarrito(estadoAnterior = estadoAnterior, libroId = libroId)
                Result.failure(Exception("Verifica tu conexión a internet"))
            }
        }
    }

    suspend fun vaciarCarrito() {
        libroDao.vaciarCarrito()
        libroDao.limpiarHuerfanos()
    }

    suspend fun sincronizarCarritoLocal(carritoServidor: CarritoDto) {


        val listaParaInsertar = carritoServidor.items.map { itemDto ->
            val existente = libroDao.obtenerPorId(libroId = itemDto.libroId)


            if (existente != null) {

                existente.copy(
                    titulo = itemDto.titulo,
                    autor = itemDto.autor,
                    portadaUrl = itemDto.portadaUrl,
                    precio = itemDto.precioUnitario,
                    enCarrito = true,
                    cantidadCarrito = itemDto.cantidad
                )

            } else {

                LibroEntity(
                    id = itemDto.libroId,
                    titulo = itemDto.titulo,
                    autor = itemDto.autor,
                    precio = itemDto.precioUnitario,
                    precioAnterior = itemDto.precioUnitario, // Asumimos sin descuento temporalmente
                    portadaUrl = itemDto.portadaUrl,
                    enCarrito = true,
                    cantidadCarrito = itemDto.cantidad,
                    enDeseados = false,

                    //Valores por defecto para campos obligatorios en Room que no vienen en el CarritoDto
                    editorial = "No disponible",
                    paginas = 0,
                    dimensiones = "",
                    enOferta = false,
                    descuentoPorcentaje = 0,
                    calificacion = 0.0,
                    cantidadOpiniones = 0,
                    encuadernacion = "No especificada"
                )
            }
        }

        libroDao.sincronizarCarritoCompleto(listaParaInsertar)
    }

    private suspend fun revertirCambioCarrito(estadoAnterior: LibroEntity?, libroId: String) {

        if (estadoAnterior == null) {

            libroDao.actualizarEstadoCarrito(
                libroId = libroId,
                enCarrito = false,
                cantidad = 0
            )

            libroDao.limpiarHuerfanos()

        } else {

            libroDao.insertarOActualizar(estadoAnterior)
        }
    }


    //Libros

    suspend fun obtenerRecomnedacionesDestacadas(limite: Int = 10): Response<List<RecomendacionDto>> {
        return api.getRecomendacionesDestacadas(limite)
    }

    suspend fun obtenerMasVendidos(limite: Int = 6): Response<LibrosPaginadosDto> {
        return api.getLibros(
            orden = "mas_vendidos",
            limit = limite
        )
    }

    suspend fun obtenerMasComentados(limite: Int = 6): Response<LibrosPaginadosDto> {
        return api.getLibros(
            orden = "mas_comentados",
            limit = limite
        )
    }

    suspend fun obtenerNovedades(limite: Int = 6): Response<LibrosPaginadosDto> {
        return api.getLibros(
            orden = "novedades",
            limit = limite
        )
    }

    //Catálogo

    suspend fun sincronizarGenerosPrincipales() {

        try {

            val response = api.getCategorias()

            if (response.isSuccessful && response.body() != null) {

                val todosLosGrupos = response.body()!!

                //Son los primeros 5 ya que solo estos géneros principales muestra la app
                val primeros5GenerosDto = todosLosGrupos
                    .filter { it.tipo.uppercase() == "GENERO" }
                    .take(5)

                val generosEntities = primeros5GenerosDto.map { dto ->
                    GeneroEntity(
                        nombre = dto.grupo,
                        tipo = dto.tipo,
                        categoriasJson = Gson().toJson(dto.categorias)
                    )
                }

                generoDao.sincronizarGeneros(generosEntities)
            }

        } catch (e: Exception) {
            Log.e("LibroRepository", "Error sincronizando géneros", e)
        }
    }

    suspend fun obtenerLibroPorId(libroId: String): Response<LibroDto> {
        return api.getLibroPorId(libroId)
    }

    suspend fun obtenerLibrosFiltrados(filtros: FiltrosCatalogo): Response<LibrosPaginadosDto> {
        return api.getLibros(
            query = filtros.query,
            categoria = filtros.categoria,
            subgeneros = filtros.subgeneros.ifEmpty { null },
            editoriales = filtros.editoriales.ifEmpty { null },
            autores = filtros.autores.ifEmpty { null },
            etiquetas = filtros.etiquetas.ifEmpty { null },
            precioMin = filtros.precioMin,
            precioMax = filtros.precioMax,
            enOferta = filtros.enOferta,
            enStock = filtros.enStock,
            formato = filtros.formato,
            orden = filtros.orden,
            page = filtros.page,
            limit = filtros.limit
        )
    }

    suspend fun obtenerFiltros(
        categoria: String? = null,
        query: String? = null
    ): Response<FiltrosDto> {
        return api.getFiltros(
            query = query,
            genero = categoria
        )
    }

    //Reseñas
    suspend fun obtenerResenasPorLibro(
        libroId: String,
        tipo: String? = null,
        soloVerificadas: Boolean? = null,
        orden: String = "recientes",
        page: Int = 1,
        limit: Int = 10
    ): Response<ResenasPaginadasDto> {

        return api.getResenasLibro(
            libroId = libroId,
            tipo = tipo,
            soloVerificadas = soloVerificadas,
            orden = orden,
            page = page,
            limit = limit
        )
    }

    private fun extraerMensajeError(response: Response<*>): String {

        return try {

            val errorBody = response.errorBody()?.string()

            if (!errorBody.isNullOrEmpty()) {

                val apiError = Gson().fromJson(errorBody, ApiErrorDto::class.java)

                apiError.message ?: apiError.error ?: "Error del servidor (${response.code()})"

            } else {
                "Error inesperado del servidor (${response.code()})"
            }

        } catch (e: Exception) {
            "Error al procesar la respuesta del servidor"
        }
    }
}