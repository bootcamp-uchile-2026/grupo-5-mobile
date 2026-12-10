package cl.bootcamp.leeconnos.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.bootcamp.leeconnos.data.api.dto.RecomendacionDto
import cl.bootcamp.leeconnos.data.mapeadores.toDataClass
import cl.bootcamp.leeconnos.data.modelos.Libro
import cl.bootcamp.leeconnos.data.repositorio.LibroRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(
        val recomendadosLibreros: List<RecomendacionDto>,
        val masVendidos: List<Libro>,
        val masComentados: List<Libro>,
        val nuevosLanzamientos: List<Libro>
    ) : HomeUiState()
    data class Error(val mensaje: String) : HomeUiState()
}

class HomeViewModel(
    private val libroRepository: LibroRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        cargarLibros()
    }

    fun cargarLibros() {

        viewModelScope.launch {

            _uiState.value = HomeUiState.Loading

            try {

                // Llamadas en paralelo
                val recomendacionesDef = async { libroRepository.obtenerRecomnedacionesDestacadas(limite = 20) }
                val masVendidosDef = async { libroRepository.obtenerMasVendidos(limite = 20) }
                val masComentadosDef = async { libroRepository.obtenerMasComentados(limite = 20) }
                val novedadesDef = async { libroRepository.obtenerNovedades(limite = 20) }

                // Esperando a que todas terminen
                val recomendacionesRes = recomendacionesDef.await()
                val masVendidosRes = masVendidosDef.await()
                val masComentadosRes = masComentadosDef.await()
                val novedadesRes = novedadesDef.await()

                // Extraemos los cuerpos (si fueron exitosas)
                val recomendacionesData = if (recomendacionesRes.isSuccessful) recomendacionesRes.body() ?: emptyList() else emptyList()
                val masVendidosData = if (masVendidosRes.isSuccessful) masVendidosRes.body()?.items ?: emptyList() else emptyList()
                val masComentadosData = if (masComentadosRes.isSuccessful) masComentadosRes.body()?.items ?: emptyList() else emptyList()
                val novedadesData = if (novedadesRes.isSuccessful) novedadesRes.body()?.items ?: emptyList() else emptyList()

                // Uso de mappers para convertir el dto a la data class Libro
                val listaMasVendidos = masVendidosData.map { it.toDataClass() }
                val listaMasComentados = masComentadosData.map { it.toDataClass() }
                val listaNovedades = novedadesData.map { it.toDataClass() }

                if (recomendacionesData.isNotEmpty() || listaMasVendidos.isNotEmpty()) {
                    _uiState.value = HomeUiState.Success(
                        recomendadosLibreros = recomendacionesData,
                        masVendidos = listaMasVendidos,
                        masComentados = listaMasComentados,
                        nuevosLanzamientos = listaNovedades
                    )
                } else {
                    _uiState.value = HomeUiState.Error("No se pudieron cargar los libros desde el servidor.")
                }

            } catch (e: Exception) {
                _uiState.value = HomeUiState.Error("Ocurrió un error inesperado")
            }
        }
    }
}