package cl.bootcamp.leeconnos.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.R
import cl.bootcamp.leeconnos.ui.components.SeccionFlitros
import cl.bootcamp.leeconnos.ui.components.bottombar.AppBottomBar
import cl.bootcamp.leeconnos.ui.components.cards.TarjetaLibro
import cl.bootcamp.leeconnos.ui.components.dialogos.DialogoFiltros
import cl.bootcamp.leeconnos.ui.components.topbar.AppTopBarDefault
import cl.bootcamp.leeconnos.ui.components.topbar.AppTopBarSimple
import cl.bootcamp.leeconnos.ui.screens.screendata.ScreenRoutes
import cl.bootcamp.leeconnos.ui.screens.screendata.SecondaryRoutes
import cl.bootcamp.leeconnos.ui.theme.AppSecondaryFontFamily
import cl.bootcamp.leeconnos.viewmodel.CatalogoUiState
import cl.bootcamp.leeconnos.viewmodel.CatalogoViewModel
import cl.bootcamp.leeconnos.viewmodel.MainViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun CatalogoScreen(
    mainViewModel: MainViewModel,
    genero: String,
    categoria: String,
    onNavigateBack: () -> Unit,
    onNavigateTo: (String) -> Unit,
    onNavigateBottomBar: (String) -> Unit
) {
    val catalogoViewModel: CatalogoViewModel = koinViewModel()
    val uiState by catalogoViewModel.uiState.collectAsState()

    val filtrosDisponibles by catalogoViewModel.filtrosDisponibles.collectAsState()
    val filtrosActivos by catalogoViewModel.filtrosActivos.collectAsState()

    val itemsCarrito by mainViewModel.itemsCarrito.collectAsState()
    val itemsDeseados by mainViewModel.itemsListaDeseados.collectAsState()

    var mostrarDialogoFiltros by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            AppTopBarDefault(
                cantidadItems = { itemsCarrito.sumOf { it.cantidad } },
                onNavigateTo = onNavigateTo,
                placeHolderBuscador = "Busca tu libro aquí",
                navigationBack = true,
                onNavigateBack = onNavigateBack
            )
        },

        bottomBar = {
            AppBottomBar(
                rutaActual = SecondaryRoutes.Catalogo.route,
                onNavigateTo = onNavigateBottomBar
            )
        },

        contentWindowInsets = WindowInsets.systemBars

    ) { paddingValues ->

        Column(
            modifier = Modifier
                .padding(paddingValues)
        ){
            Text(
                text = categoria,
                style = MaterialTheme.typography.titleMedium,
                fontFamily = AppSecondaryFontFamily,
                modifier = Modifier
                    .padding(start = 20.dp)
                    .padding(vertical = 24.dp)
            )

            when(val estadoActual = uiState) {

                is CatalogoUiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.CenterHorizontally))
                }

                is CatalogoUiState.Error -> {
                    Text(text = estadoActual.mensaje, color = MaterialTheme.colorScheme.error)
                }

                is CatalogoUiState.Success -> {

                    val libros = estadoActual.libros

                    SeccionFlitros(
                        texto = "Filtrar y ordenar",
                        cantidadResultados = "${libros.size} resultados",
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { mostrarDialogoFiltros = true }
                            .padding(horizontal = 16.dp)
                            .padding(bottom = 16.dp)
                    )

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2),
                        verticalArrangement = Arrangement.spacedBy(24.dp),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        modifier = Modifier
                            .padding(horizontal = 16.dp)
                    ) {
                        items(libros) { libro ->

                            val esDeseado = itemsDeseados.any { it.id == libro.id }
                            val libroActualizado = libro.copy(estaEnListaDeseados = esDeseado)

                            TarjetaLibro(
                                libro = libroActualizado,
                                onCardClick = {
                                    mainViewModel.seleccionarLibro(libro)
                                    onNavigateTo(SecondaryRoutes.FichaLibro.route)
                                },
                                onDeseadosClick = {
                                    if (esDeseado) {
                                        mainViewModel.eliminarItemListaDeseados(libro.id)

                                    } else {
                                        mainViewModel.agregarItemListaDeseados(libro)
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .wrapContentHeight()
                            )
                        }
                    }
                }
            }
        }
    }

    if (mostrarDialogoFiltros) {
        DialogoFiltros(
            filtrosDisponibles = filtrosDisponibles,
            filtrosActuales = filtrosActivos,
            onDismiss = { mostrarDialogoFiltros = false },
            onAplicar = { nuevosFiltros ->
                catalogoViewModel.aplicarFiltros(nuevosFiltros)
            },
            onLimpiar = {
                catalogoViewModel.limpiarFiltros()
            }
        )
    }
}