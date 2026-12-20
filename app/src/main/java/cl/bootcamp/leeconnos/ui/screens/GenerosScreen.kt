package cl.bootcamp.leeconnos.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import cl.bootcamp.leeconnos.R
import cl.bootcamp.leeconnos.data.api.dto.GrupoCategoriasDto
import cl.bootcamp.leeconnos.ui.components.ItemGenero
import cl.bootcamp.leeconnos.ui.components.bottombar.AppBottomBar
import cl.bootcamp.leeconnos.ui.components.dialogos.DialogoGenero
import cl.bootcamp.leeconnos.ui.components.topbar.AppTopBarDefault
import cl.bootcamp.leeconnos.ui.screens.screendata.ScreenRoutes
import cl.bootcamp.leeconnos.ui.theme.AppSecondaryFontFamily
import cl.bootcamp.leeconnos.utils.obtenerImagerParaGenero
import cl.bootcamp.leeconnos.viewmodel.GenerosUiState
import cl.bootcamp.leeconnos.viewmodel.GenerosViewModel
import cl.bootcamp.leeconnos.viewmodel.MainViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun GenerosScreen(
    mainViewModel: MainViewModel,
    onNavigateBottomBar: (String) -> Unit,
    onNavigateTo: (String) -> Unit
){
    val generosViewModel: GenerosViewModel = koinViewModel()
    val uiState by generosViewModel.uiState.collectAsState()
    val itemsCarrito by mainViewModel.itemsCarrito.collectAsState()

    var grupoSeleccionado by remember { mutableStateOf<GrupoCategoriasDto?>(null) }

    Scaffold(
        topBar = {
            AppTopBarDefault(
                cantidadItems = { itemsCarrito.sumOf { it.cantidad } },
                onNavigateTo = onNavigateTo,
                placeHolderBuscador = "Busca tu libro aquí"
            )
        },

        bottomBar = {
            AppBottomBar(
                rutaActual = ScreenRoutes.GENEROS.route,
                onNavigateTo = onNavigateBottomBar
            )
        },

        contentWindowInsets = WindowInsets.systemBars

    ) { paddingValues ->

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(vertical = 24.dp)
        ) {

            Text(
                text = "Explora por géneros",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                fontFamily = AppSecondaryFontFamily,
                modifier = Modifier.padding(bottom = 53.dp)
            )

            when(val estadoActual = uiState) {

                is GenerosUiState.Loading -> {
                    CircularProgressIndicator(modifier = Modifier.padding(top = 32.dp))
                }

                is GenerosUiState.Error -> {
                    Text(
                        text = "Error: ${estadoActual.mensaje}",
                        style = MaterialTheme.typography.bodyLarge
                    )
                }

                is GenerosUiState.Success -> {

                    val generos = estadoActual.generosPrincipales

                    LazyVerticalGrid(
                        columns = GridCells.Fixed(2), //Siempre como máximo 2 columnas
                        verticalArrangement = Arrangement.spacedBy(18.dp),
                        horizontalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .padding(horizontal = 64.dp)
                    ) {

                        itemsIndexed(
                            items = generos,
                            span = { index, _ ->

                                val esUltimoImpar = (index == generos.lastIndex) && (generos.size % 2 != 0)

                                GridItemSpan(if (esUltimoImpar) 2 else 1)

                            }) { index, grupo ->

                            val esUltimoImpar = (index == generos.lastIndex) && (generos.size % 2 != 0)

                            ItemGenero(
                                imagen = obtenerImagerParaGenero(grupo.grupo),
                                nombre = grupo.grupo,
                                ocupaDobleEspacio = esUltimoImpar,
                                onClick = {
                                    grupoSeleccionado = grupo
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    grupoSeleccionado?.let { grupo ->

        Dialog(
            onDismissRequest = { grupoSeleccionado = null }
        ) {

            DialogoGenero(
                nombreGenero = grupo.grupo,
                imagenGenero = obtenerImagerParaGenero(grupo.grupo),
                categorias = grupo.categorias.map { it.nombre },
                onDismiss = { grupoSeleccionado = null },
                onCategoriaClick = { categoriaSeleccionada ->
                    grupoSeleccionado = null

                    onNavigateTo(categoriaSeleccionada)
                }
            )
        }
    }
}