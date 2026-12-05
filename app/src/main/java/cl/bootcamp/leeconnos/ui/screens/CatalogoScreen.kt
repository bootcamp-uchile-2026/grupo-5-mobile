package cl.bootcamp.leeconnos.ui.screens

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cl.bootcamp.leeconnos.ui.components.bottombar.AppBottomBar
import cl.bootcamp.leeconnos.ui.components.topbar.AppTopBarSimple
import cl.bootcamp.leeconnos.ui.screens.screendata.ScreenRoutes
import cl.bootcamp.leeconnos.ui.screens.screendata.SecondaryRoutes

@Composable
fun CatalogoScreen(
    categoria: String,
    onNavigateBack: () -> Unit,
    onNavigateTo: (String) -> Unit
) {

    Scaffold(
        topBar = {
            AppTopBarSimple(
                titulo = SecondaryRoutes.Catalogo.title
            )
        },

        bottomBar = {
            AppBottomBar(
                rutaActual = SecondaryRoutes.Catalogo.route,
                onNavigateTo = onNavigateTo
            )
        },

        contentWindowInsets = WindowInsets.systemBars


    ) { paddingValues ->

        Text(
            text = categoria,
            modifier = Modifier.padding(paddingValues)
        )
    }
}