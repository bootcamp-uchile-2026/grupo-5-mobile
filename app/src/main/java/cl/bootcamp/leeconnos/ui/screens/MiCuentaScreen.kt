package cl.bootcamp.leeconnos.ui.screens

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import cl.bootcamp.leeconnos.ui.components.bottombar.AppBottomBar
import cl.bootcamp.leeconnos.ui.components.topbar.AppTopBarPrincipal
import cl.bootcamp.leeconnos.ui.screens.screendata.ScreenRoutes
import cl.bootcamp.leeconnos.viewmodel.MainViewModel
import cl.bootcamp.leeconnos.viewmodel.MiCuentaViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun MiCuentaScreen(
    mainViewModel: MainViewModel,
    onNavigateBottomBar: (String) -> Unit
){


    val isDark by mainViewModel.isDarkMode.collectAsStateWithLifecycle()

    val miCuentaViewModel: MiCuentaViewModel = koinViewModel()

    Scaffold(
        topBar = {
            AppTopBarPrincipal(
                navigationBack = false,
                buscador = false,
                listaDeseados = false,
                carrito = false,
                titulo = ScreenRoutes.MI_CUENTA.title
            )
        },

        bottomBar = {
            AppBottomBar(
                rutaActual = ScreenRoutes.MI_CUENTA.route,
                onNavigateTo = onNavigateBottomBar
            )
        },

        contentWindowInsets = WindowInsets.systemBars

        
    ) { paddingValues ->

        LazyColumn(
            contentPadding = PaddingValues(bottom = 80.dp),
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues)
                .padding(vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            item {
                Column(
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                ) {

                    val temaActualOscuro = isDark ?: isSystemInDarkTheme()

                    IconButton(
                        onClick = { mainViewModel.toggleDarkMode(temaActualOscuro) }
                    ) {
                        Icon(
                            imageVector = if (temaActualOscuro) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = "Cambiar tema"
                        )
                    }

                    IconButton(
                        onClick = { miCuentaViewModel.onCerrarSesion() }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Logout,
                            contentDescription = "Cerrar sesión"
                        )
                    }
                }
            }
        }
    }
}