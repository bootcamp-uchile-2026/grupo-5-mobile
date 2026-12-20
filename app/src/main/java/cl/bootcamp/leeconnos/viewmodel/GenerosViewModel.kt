package cl.bootcamp.leeconnos.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.bootcamp.leeconnos.data.api.dto.GrupoCategoriasDto
import cl.bootcamp.leeconnos.data.local.database.GeneroEntity
import cl.bootcamp.leeconnos.data.repositorio.LibroRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.WhileSubscribed
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed class GenerosUiState {
    object Loading : GenerosUiState()
    data class Success(val generosPrincipales: List<GeneroEntity>) : GenerosUiState()
}

class GenerosViewModel(
    private val libroRepository: LibroRepository
) : ViewModel() {

    val uiState: StateFlow<GenerosUiState> = libroRepository.generosPrincipales
        .map { listaGeneros ->
            if (listaGeneros.isEmpty()) {
                GenerosUiState.Loading

            } else {
                GenerosUiState.Success(listaGeneros)
            }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = GenerosUiState.Loading
        )

    init {
        sincronizarGeneros()
    }

    fun sincronizarGeneros() {

        viewModelScope.launch {
            libroRepository.sincronizarGenerosPrincipales()
        }
    }
}
