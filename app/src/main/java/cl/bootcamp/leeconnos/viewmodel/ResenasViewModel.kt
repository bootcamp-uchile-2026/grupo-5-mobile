package cl.bootcamp.leeconnos.viewmodel

import androidx.lifecycle.SavedStateHandle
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

sealed class TodasResenasUiState {

    object Loading : TodasResenasUiState()
    data class Success(
        val resenas: List<Resena>,
        val resumen: ResumenResenasDto?,
        val totalResenas: Int
    ) : TodasResenasUiState()
    data class Error(val mensaje: String) : TodasResenasUiState()
}

class ResenasViewModel(
    private val libroRepository: LibroRepository,
    savedStateHandle: SavedStateHandle
): ViewModel() {

    private val libroId: String = savedStateHandle.get<String>("libroId") ?: ""

    private val _uiState = MutableStateFlow<TodasResenasUiState>(TodasResenasUiState.Loading)
    val uiState: StateFlow<TodasResenasUiState> = _uiState.asStateFlow()

    private var ordenActual: String = "recientes"

    init {

        if (libroId.isNotBlank()) {
            cargarTodasLasResenas()

        } else {
            _uiState.value = TodasResenasUiState.Error("Libro no encontrado")
        }
    }

    fun cargarTodasLasResenas(orden: String = ordenActual) {
        ordenActual = orden

        viewModelScope.launch {
            _uiState.value = TodasResenasUiState.Loading

            try {

                val respuesta = libroRepository.obtenerResenasPorLibro(
                    libroId = libroId,
                    orden = ordenActual,
                    limit = 50
                )

                if (respuesta.isSuccessful && respuesta.body() != null) {
                    val datosPaginados = respuesta.body()!!
                    val listaResenas = datosPaginados.items.map { it.toDataClass() }

                    _uiState.value = TodasResenasUiState.Success(
                        resenas = listaResenas,
                        resumen = datosPaginados.resumen,
                        totalResenas = datosPaginados.total
                    )
                } else {
                    _uiState.value = TodasResenasUiState.Error("No se pudieron cargar las reseñas.")
                }
            } catch (e: Exception) {
                _uiState.value = TodasResenasUiState.Error("Error de conexión al cargar las reseñas.")
            }
        }
    }
}