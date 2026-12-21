package cl.bootcamp.leeconnos.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import cl.bootcamp.leeconnos.ui.components.bottombar.AppBottomBar
import cl.bootcamp.leeconnos.ui.components.topbar.AppTopBarDefault
import cl.bootcamp.leeconnos.ui.components.topbar.AppTopBarSimple
import cl.bootcamp.leeconnos.ui.screens.screendata.ScreenRoutes
import cl.bootcamp.leeconnos.ui.screens.screendata.SecondaryRoutes
import cl.bootcamp.leeconnos.viewmodel.MainViewModel

@Composable
fun CatalogoScreen(
    mainViewModel: MainViewModel,
    genero: String,
    categoria: String,
    onNavigateBack: () -> Unit,
    onNavigateTo: (String) -> Unit,
    onNavigateBottomBar: (String) -> Unit
) {
    val itemsCarrito by mainViewModel.itemsCarrito.collectAsState()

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
                rutaActual = SecondaryRoutes.Catalogo.route,
                onNavigateTo = onNavigateBottomBar
            )
        },

        contentWindowInsets = WindowInsets.systemBars


    ) { paddingValues ->

        Column {
            Text(
                text = genero,
                modifier = Modifier.padding(paddingValues)
            )

            Text(
                text = categoria,
                modifier = Modifier.padding(paddingValues)
            )
        }
    }
}