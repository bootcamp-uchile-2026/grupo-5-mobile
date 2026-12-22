package cl.bootcamp.leeconnos.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.bootcamp.leeconnos.data.api.dto.FiltrosDto
import cl.bootcamp.leeconnos.data.api.dto.LibrosPaginadosDto
import cl.bootcamp.leeconnos.data.mapeadores.toDataClass
import cl.bootcamp.leeconnos.data.modelos.FiltrosCatalogo
import cl.bootcamp.leeconnos.data.modelos.Libro
import cl.bootcamp.leeconnos.data.repositorio.LibroRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.Response

sealed class CatalogoUiState {
    object Loading : CatalogoUiState()
    data class Success(
        val libros: List<Libro>,
        val totalResultados: Int
    ) : CatalogoUiState()
    data class Error(val mensaje: String) : CatalogoUiState()
}

class CatalogoViewModel(
    private val libroRepository: LibroRepository,
    savedStateHandle: SavedStateHandle //Necesario para poder extraer parámetros de navegación, esto lo inyecta koin
) : ViewModel() {

    private val categoriaInicial: String = savedStateHandle.get<String>("categoria") ?: ""

    private val _uiState = MutableStateFlow<CatalogoUiState>(CatalogoUiState.Loading)
    val uiState: StateFlow<CatalogoUiState> = _uiState.asStateFlow()

    private val _filtros = MutableStateFlow<FiltrosDto?>(null)
    val filtrosDisponibles: StateFlow<FiltrosDto?> = _filtros.asStateFlow()

    private val _filtrosActivos = MutableStateFlow(
        FiltrosCatalogo(categoria = categoriaInicial.ifBlank { null })
    )
    val filtrosActivos: StateFlow<FiltrosCatalogo> = _filtrosActivos.asStateFlow()

    init {

        if (categoriaInicial.isNotBlank()) {
            cargarDatosIniciales()

        } else {
            _uiState.value = CatalogoUiState.Error("Falta la categoría para cargar el catálogo")
        }
    }

    private fun cargarDatosIniciales() {

        viewModelScope.launch {

            try {

                val peticionLibros = async { libroRepository.obtenerLibrosFiltrados(_filtrosActivos.value) }
                val peticionFiltros = async { libroRepository.obtenerFiltros(categoria = categoriaInicial) }

                val respuestaLibros = peticionLibros.await()
                val respuestaFiltros = peticionFiltros.await()

                if (respuestaFiltros.isSuccessful) {
                    _filtros.value = respuestaFiltros.body()
                }

                procesarRespuestaLibros(respuestaLibros)

            } catch (e: Exception) {
                _uiState.value = CatalogoUiState.Error("Error de conexión al cargar el catálogo.")
            }
        }
    }

    private fun cargarLibrosConFiltros(filtros: FiltrosCatalogo) {

        viewModelScope.launch {

            _uiState.value = CatalogoUiState.Loading

            try {

                val respuesta = libroRepository.obtenerLibrosFiltrados(filtros)
                procesarRespuestaLibros(respuesta)

            } catch (e: Exception) {
                _uiState.value = CatalogoUiState.Error("Error al aplicar los filtros.")
            }
        }
    }

    private fun procesarRespuestaLibros(respuesta: Response<LibrosPaginadosDto>) {

        if (respuesta.isSuccessful && respuesta.body() != null) {

            val datosPaginados = respuesta.body()!!

            val listaLibros = datosPaginados.items.map { it.toDataClass() }

            if (listaLibros.isNotEmpty()) {

                _uiState.value = CatalogoUiState.Success(
                    libros = listaLibros,
                    totalResultados = datosPaginados.total
                )

            } else {
                _uiState.value = CatalogoUiState.Error("No se encontraron libros para estos filtros.")
            }

        } else {
            _uiState.value = CatalogoUiState.Error("Hubo un problema al consultar el catálogo. (Error ${respuesta.code()})")
        }
    }

    //Filtros de la pantalla
    fun aplicarFiltros(nuevosFiltros: FiltrosCatalogo) {

        val filtrosActualizados = nuevosFiltros.copy(
            categoria = categoriaInicial.ifBlank { null },
            page = 1
        )

        _filtrosActivos.value = filtrosActualizados
        cargarLibrosConFiltros(filtrosActualizados)
    }

    fun cambiarOrden(nuevoOrden: String) {

        val filtrosActualizados = _filtrosActivos.value.copy(
            orden = nuevoOrden,
            page = 1
        )

        _filtrosActivos.value = filtrosActualizados
        cargarLibrosConFiltros(filtrosActualizados)
    }

    fun limpiarFiltros() {

        val filtrosBase = FiltrosCatalogo(
            categoria = categoriaInicial.ifBlank { null }
        )

        _filtrosActivos.value = filtrosBase
        cargarLibrosConFiltros(filtrosBase)
    }
}