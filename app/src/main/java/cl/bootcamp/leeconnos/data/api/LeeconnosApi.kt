package cl.bootcamp.leeconnos.data.api

import cl.bootcamp.leeconnos.data.api.dto.AgregarCarritoRequest
import cl.bootcamp.leeconnos.data.api.dto.AuthFacebookRequestDto
import cl.bootcamp.leeconnos.data.api.dto.AuthGoogleRequestDto
import cl.bootcamp.leeconnos.data.api.dto.AuthRequestDto
import cl.bootcamp.leeconnos.data.api.dto.AuthResponseDto
import cl.bootcamp.leeconnos.data.api.dto.CarritoDto
import cl.bootcamp.leeconnos.data.api.dto.CrearDireccionRequestDto
import cl.bootcamp.leeconnos.data.api.dto.DireccionDto
import cl.bootcamp.leeconnos.data.api.dto.FiltrosDto
import cl.bootcamp.leeconnos.data.api.dto.GrupoCategoriasDto
import cl.bootcamp.leeconnos.data.api.dto.LibroDto
import cl.bootcamp.leeconnos.data.api.dto.LibrosPaginadosDto
import cl.bootcamp.leeconnos.data.api.dto.ListaDeseadosDto
import cl.bootcamp.leeconnos.data.api.dto.ModificarCantidadRequest
import cl.bootcamp.leeconnos.data.api.dto.RecomendacionDto
import cl.bootcamp.leeconnos.data.api.dto.RefreshTokenRequestDto
import cl.bootcamp.leeconnos.data.api.dto.RegistroRequestDto
import cl.bootcamp.leeconnos.data.api.dto.ResenasPaginadasDto
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.Query

interface LeeconnosApi {

    //Autorización
    @POST("auth/login")
    suspend fun login(
        @Body request: AuthRequestDto
    ): Response<AuthResponseDto>

    @POST("auth/registro")
    suspend fun registro(
        @Body request: RegistroRequestDto
    ): Response<AuthResponseDto>

    @POST("auth/google")
    suspend fun loginGoogle(
        @Body request: AuthGoogleRequestDto
    ): Response<AuthResponseDto>

    @POST("auth/facebook")
    suspend fun loginFacebook(
        @Body request: AuthFacebookRequestDto
    ): Response<AuthResponseDto>

    @POST("auth/refresh")
    fun refreshToken(
        @Body request: RefreshTokenRequestDto
    ): Call<AuthResponseDto>

    @POST("auth/logout")
    suspend fun logout(
        @Body request: RefreshTokenRequestDto
    ): Response<Unit>

    //Libros
    @GET("libros")
    suspend fun getLibros(
        @Query("q") query: String? = null,
        @Query("genero") genero: String? = null,
        @Query("autor") autor: String? = null,
        @Query("autores") autores: List<String>? = null,
        @Query("editorial") editorial: String? = null,
        @Query("editoriales") editoriales: List<String>? = null,
        @Query("subgenero") subgenero: String? = null,
        @Query("subgeneros") subgeneros: List<String>? = null,
        @Query("categoria") categoria: String? = null,
        @Query("etiquetas") etiquetas: List<String>? = null,
        @Query("enOferta") enOferta: Boolean? = null,
        @Query("calificacionMin") calificacionMin: Float? = null,
        @Query("formato") formato: String? = null,
        @Query("estado") estado: String? = null,
        @Query("precioMin") precioMin: Int? = null,
        @Query("precioMax") precioMax: Int? = null,
        @Query("enStock") enStock: Boolean? = null,
        @Query("orden") orden: String? = "novedades",
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 12
    ): Response<LibrosPaginadosDto>

    @GET("libros/{id}")
    suspend fun getLibroPorId(
        @Path("id") libroId: String
    ): Response<LibroDto>

    @GET("recomendaciones/destacadas")
    suspend fun getRecomendacionesDestacadas(
        @Query("limite") limite: Int = 10
    ): Response<List<RecomendacionDto>>

    @GET("libros/categorias")
    suspend fun getCategorias(): Response<List<GrupoCategoriasDto>>

    @GET("libros/filtros")
    suspend fun getFiltros(
        @Query("q") query: String? = null,
        @Query("genero") genero: String? = null
    ): Response<FiltrosDto>

    //Reseñas
    @GET("libros/{libroId}/resenas")
    suspend fun getResenasLibro(
        @Path("libroId") libroId: String,
        @Query("tipo") tipo: String? = null,
        @Query("soloVerificadas") soloVerificadas: Boolean? = null,
        @Query("orden") orden: String? = "recientes",
        @Query("page") page: Int = 1,
        @Query("limit") limit: Int = 10
    ): Response<ResenasPaginadasDto>

    //Carrito
    @GET("carrito")
    suspend fun getCarrito(): Response<CarritoDto>

    @POST("carrito/items")
    suspend fun agregarAlCarrito(
        @Body request: AgregarCarritoRequest
    ): Response<CarritoDto>

    @PATCH("carrito/items/{libroId}")
    suspend fun modificarCantidadCarrito(
        @Path("libroId") libroId: String,
        @Body request: ModificarCantidadRequest
    ): Response<CarritoDto>

    @DELETE("carrito/items/{libroId}")
    suspend fun eliminarDelCarrito(
        @Path("libroId") libroId: String
    ): Response<CarritoDto>

    //Lista de deseados
    @GET("listas-deseos/favoritos")
    suspend fun getListaDeseados(): Response<ListaDeseadosDto>

    @POST("listas-deseos/favoritos/libros/{libroId}")
    suspend fun agregarADeseados(
        @Path("libroId") libroId: String
    ): Response<ListaDeseadosDto>

    @DELETE("listas-deseos/favoritos/libros/{libroId}")
    suspend fun eliminarDeDeseados(
        @Path("libroId") libroId: String
    ): Response<ListaDeseadosDto>

    //Direcciones
    @GET("direcciones")
    suspend fun obtenerDirecciones(): Response<List<DireccionDto>>

    @POST("direcciones")
    suspend fun crearDireccion(
        @Body request: CrearDireccionRequestDto
    ): Response<DireccionDto>
}