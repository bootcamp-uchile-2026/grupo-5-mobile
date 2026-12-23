package cl.bootcamp.leeconnos.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.bootcamp.leeconnos.data.api.dto.ResumenResenasDto
import cl.bootcamp.leeconnos.data.mapeadores.toDataClass
import cl.bootcamp.leeconnos.data.modelos.Resena
import cl.bootcamp.leeconnos.data.repositorio.LibroRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class ResenasUiState {
    object Loading : ResenasUiState()
    data class Success(
        val resenas: List<Resena>,
        val resumen: ResumenResenasDto?
    ) : ResenasUiState()
    data class Error(val mensaje: String) : ResenasUiState()
}

class FichaLibroViewModel(
    private val libroRepository: LibroRepository
): ViewModel() {

    private val _uiState = MutableStateFlow<ResenasUiState>(ResenasUiState.Loading)
    val uiState: StateFlow<ResenasUiState> = _uiState.asStateFlow()

    private var libroActualId: String? = null

    private val _filtroTipo = MutableStateFlow<String?>(null)
    val filtroTipo: StateFlow<String?> = _filtroTipo.asStateFlow()

    fun cargarResenas(libroId: String, tipo: String? = null) {

        libroActualId = libroId
        _filtroTipo.value = tipo

        viewModelScope.launch {

            _uiState.value = ResenasUiState.Loading

            try {

                val respuesta = libroRepository.obtenerResenasPorLibro(
                    libroId = libroId,
                    tipo = tipo,
                    limit = 20
                )

                if (respuesta.isSuccessful && respuesta.body() != null) {

                    val datosPaginados = respuesta.body()!!
                    val listaResenas = datosPaginados.items.map { it.toDataClass() }

                    _uiState.value = ResenasUiState.Success(
                        resenas = listaResenas,
                        resumen = datosPaginados.resumen
                    )

                } else {
                    _uiState.value = ResenasUiState.Error("Hubo un problema al consultar las reseñas.")
                }

            } catch (e: Exception) {
                _uiState.value = ResenasUiState.Error("Error al cargar las reseñas de este libro.")
            }
        }
    }

    fun aplicarFiltro(tipo: String?) {
        val libroId = libroActualId ?: return
        cargarResenas(libroId, tipo)
    }
}