package cl.bootcamp.leeconnos.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.bootcamp.leeconnos.data.api.dto.GrupoCategoriasDto
import cl.bootcamp.leeconnos.data.repositorio.LibroRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class GenerosUiState {
    object Loading : GenerosUiState()
    data class Success(val generosPrincipales: List<GrupoCategoriasDto>) : GenerosUiState()
    data class Error(val mensaje: String) : GenerosUiState()
}

data class GenerosViewModel(
    private val libroRepository: LibroRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<GenerosUiState>(GenerosUiState.Loading)
    val uiState: StateFlow<GenerosUiState> = _uiState.asStateFlow()

    init {
        cargarGeneros()
    }

    fun cargarGeneros() {

        viewModelScope.launch {

            _uiState.value = GenerosUiState.Loading

            try {
                val response = libroRepository.obtenerGruposCategorias()

                if (response.isSuccessful && response.body() != null) {

                    val todosLosGrupos = response.body()!!

                    val primeros5Generos = todosLosGrupos
                        .filter { it.tipo.uppercase() == "GENERO" }
                        .take(5) // Se obtienen solo los primeros 5 ya que son los que muestra el wireframe

                    _uiState.value = GenerosUiState.Success(primeros5Generos)

                } else {
                    _uiState.value = GenerosUiState.Error("No se pudieron cargar los géneros.")
                }

            } catch (e: Exception) {
                _uiState.value = GenerosUiState.Error("Error de conexión.")
            }
        }
    }
}
