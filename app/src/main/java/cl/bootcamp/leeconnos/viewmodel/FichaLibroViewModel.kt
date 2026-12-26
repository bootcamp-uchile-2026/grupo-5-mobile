package cl.bootcamp.leeconnos.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import cl.bootcamp.leeconnos.data.api.dto.ResumenResenasDto
import cl.bootcamp.leeconnos.data.mapeadores.toDataClass
import cl.bootcamp.leeconnos.data.modelos.Libro
import cl.bootcamp.leeconnos.data.modelos.Resena
import cl.bootcamp.leeconnos.data.repositorio.LibroRepository
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class FichaLibroUiState {
    object Loading : FichaLibroUiState()
    data class Success(
        val libro: Libro,
        val resenas: List<Resena>,
        val resumen: ResumenResenasDto?
    ) : FichaLibroUiState()
    data class Error(val mensaje: String) : FichaLibroUiState()
}

class FichaLibroViewModel(
    private val libroRepository: LibroRepository
): ViewModel() {

    private val _uiState = MutableStateFlow<FichaLibroUiState>(FichaLibroUiState.Loading)
    val uiState: StateFlow<FichaLibroUiState> = _uiState.asStateFlow()
    private var libroActualId: String? = null

    private val _filtroTipo = MutableStateFlow<String?>(null)
    val filtroTipo: StateFlow<String?> = _filtroTipo.asStateFlow()

    fun cargarFicha(libroId: String, tipo: String? = null) {

        libroActualId = libroId
        _filtroTipo.value = tipo

        viewModelScope.launch {

            _uiState.value = FichaLibroUiState.Loading

            try {
                val peticionLibro = async { libroRepository.obtenerLibroPorId(libroId) }
                val peticionResenas = async {

                    libroRepository.obtenerResenasPorLibro(
                        libroId = libroId,
                        tipo = tipo,
                        limit = 20
                    )
                }

                val respuestaLibro = peticionLibro.await()
                val respuestaResenas = peticionResenas.await()

                if (respuestaLibro.isSuccessful && respuestaLibro.body() != null) {

                    val libroMapeado = respuestaLibro.body()!!.toDataClass()

                    val listaResenas = if (respuestaResenas.isSuccessful) {
                        respuestaResenas.body()?.items?.map { it.toDataClass() } ?: emptyList()
                    } else {
                        emptyList()
                    }

                    val resumenResenas = if (respuestaResenas.isSuccessful) {
                        respuestaResenas.body()?.resumen
                    } else {
                        null
                    }

                    _uiState.value = FichaLibroUiState.Success(
                        libro = libroMapeado,
                        resenas = listaResenas,
                        resumen = resumenResenas
                    )

                } else {
                    _uiState.value = FichaLibroUiState.Error("Hubo un problema al consultar las reseñas.")
                }

            } catch (e: Exception) {
                _uiState.value = FichaLibroUiState.Error("Error al cargar las reseñas de este libro.")
            }
        }
    }

    fun aplicarFiltro(tipo: String?) {
        val libroId = libroActualId ?: return
        cargarFicha(libroId, tipo)
    }
}