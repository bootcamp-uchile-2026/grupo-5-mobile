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
import cl.bootcamp.leeconnos.ui.components.ItemGenero
import cl.bootcamp.leeconnos.ui.components.bottombar.AppBottomBar
import cl.bootcamp.leeconnos.ui.components.dialogos.DialogoGenero
import cl.bootcamp.leeconnos.ui.components.topbar.AppTopBarDefault
import cl.bootcamp.leeconnos.ui.screens.screendata.ScreenRoutes
import cl.bootcamp.leeconnos.ui.theme.AppSecondaryFontFamily
import cl.bootcamp.leeconnos.viewmodel.MainViewModel

@Composable
fun GenerosScreen(
    mainViewModel: MainViewModel,
    onNavigateBottomBar: (String) -> Unit,
    onNavigateTo: (String) -> Unit
){
    val itemsCarrito by mainViewModel.itemsCarrito.collectAsState()

    //TODO: Cambiar por obtenerlos desde viewmodel
    var mostrarDialogo by remember { mutableStateOf(false) }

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

        //TODO: Cambiar por obtenerlos desde viewmodel -> repositorio -> Room/API
        val generosDummy = listOf("Ficción", "No Ficción", "Arte y Diseño", "Bienestar", "Negocios")
        val imagenesDummy = listOf(R.drawable.genero_ficcion, R.drawable.genero_no_ficcion, R.drawable.genero_arte_y_diseno, R.drawable.genero_bienestar, R.drawable.genero_negocios)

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
                modifier = Modifier.padding(bottom = 24.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(2), //Siempre como máximo 2 columnas
                verticalArrangement = Arrangement.spacedBy(24.dp),
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .padding(vertical = 16.dp, horizontal = 16.dp)
            ) {

                items(
                    count = generosDummy.size,
                    span = { index ->

                        val esUltimoImpar = (index == generosDummy.lastIndex) && (generosDummy.size % 2 != 0)

                        GridItemSpan(if (esUltimoImpar) 2 else 1)

                    }) { index ->

                    val esUltimoImpar = (index == generosDummy.lastIndex) && (generosDummy.size % 2 != 0)

                    val genero = generosDummy[index]

                    ItemGenero(
                        imagen = imagenesDummy[index],
                        nombre = genero,
                        ocupaDobleEspacio = esUltimoImpar,
                        onClick = {
                            mostrarDialogo = !mostrarDialogo
                        }
                    )
                }
            }
        }
    }

    if (mostrarDialogo) {

        Dialog(
            onDismissRequest = { mostrarDialogo = false }
        ) {

            DialogoGenero(
                nombreGenero = "Ficción",
                imagenGenero = R.drawable.genero_ficcion,
                categorias = listOf("categoria 1", "categoria 2", "categoria 3", "categoria 4"),
                onDismiss = { mostrarDialogo = false },
                onCategoriaClick = onNavigateTo
            )
        }
    }
}