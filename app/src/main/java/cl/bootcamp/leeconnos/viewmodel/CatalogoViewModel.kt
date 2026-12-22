package cl.bootcamp.leeconnos.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.bootcamp.leeconnos.data.mapeadores.toDataClass
import cl.bootcamp.leeconnos.data.modelos.Libro
import cl.bootcamp.leeconnos.data.repositorio.LibroRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class CatalogoUiState {
    object Loading : CatalogoUiState()
    data class Success(val libros: List<Libro>) : CatalogoUiState()
    data class Error(val mensaje: String) : CatalogoUiState()
}

class CatalogoViewModel(
    private val libroRepository: LibroRepository,
    savedStateHandle: SavedStateHandle //Necesario para poder extraer parámetros de navegación, esto lo inyecta koin
) : ViewModel() {

    private val _uiState = MutableStateFlow<CatalogoUiState>(CatalogoUiState.Loading)
    val uiState: StateFlow<CatalogoUiState> = _uiState.asStateFlow()

    init {

        val genero = savedStateHandle.get<String>("genero") ?: ""
        val categoria = savedStateHandle.get<String>("categoria") ?: ""

        if (genero.isNotBlank() && categoria.isNotBlank()) {
            cargarCatalogo(genero, categoria)

        } else {
            _uiState.value = CatalogoUiState.Error("Faltan parámetros de búsqueda")
        }
    }

    private fun cargarCatalogo(genero: String, categoria: String) {

        viewModelScope.launch {

            _uiState.value = CatalogoUiState.Loading

            try {

                val peticionCoincidenciaExacta = async { libroRepository.obtenerLibrosPorGeneroYCategoria(genero, categoria) }
                val peticionCoincidenciaParcial = async { libroRepository.obtenerLibrosPorGenero(categoria) }

                val respuestaExacta = peticionCoincidenciaExacta.await()
                val respuestaParcial = peticionCoincidenciaParcial.await()

                val listaExacta = if (respuestaExacta.isSuccessful) respuestaExacta.body()?.items ?: emptyList() else emptyList()
                val listaParcial = if (respuestaParcial.isSuccessful) respuestaParcial.body()?.items ?: emptyList() else emptyList()

                val librosExactos = listaExacta.map { it.toDataClass() }
                val librosParciales = listaParcial.map { it.toDataClass() }

                val librosFinales = (librosExactos + librosParciales).distinctBy { it.id }

                if (librosFinales.isNotEmpty()) {
                    _uiState.value = CatalogoUiState.Success(librosFinales)

                } else {
                    _uiState.value = CatalogoUiState.Error("No se encontraron libros para esta categoría.")
                }

            } catch (e: Exception) {
                _uiState.value = CatalogoUiState.Error("Error al cargar el catálogo.")
            }
        }
    }
}