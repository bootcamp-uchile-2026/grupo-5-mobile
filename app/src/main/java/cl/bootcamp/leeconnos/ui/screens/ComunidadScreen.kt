package cl.bootcamp.leeconnos.ui.screens

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cl.bootcamp.leeconnos.ui.components.bottombar.AppBottomBar
import cl.bootcamp.leeconnos.ui.components.topbar.AppTopBarPrincipal
import cl.bootcamp.leeconnos.ui.screens.screendata.ScreenRoutes

@Composable
fun ComunidadScreen(
    onNavigateBottomBar: (String) -> Unit
){

    Scaffold(
        topBar = {
            AppTopBarPrincipal(
                navigationBack = false,
                buscador = false,
                listaDeseados = false,
                carrito = false,
                titulo = ScreenRoutes.COMUNIDAD.title
            )
        },

        bottomBar = {
            AppBottomBar(
                rutaActual = ScreenRoutes.COMUNIDAD.route,
                onNavigateTo = onNavigateBottomBar
            )
        },

        contentWindowInsets = WindowInsets.systemBars

    ) { paddingValues ->

        Text(
            text = "Comunidad",
            modifier = Modifier.padding(paddingValues)
        )
    }
}