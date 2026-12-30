package cl.bootcamp.leeconnos.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.ui.components.EncabezadoValoracionResena
import cl.bootcamp.leeconnos.ui.components.TextoCalificacionResenaGradiente
import cl.bootcamp.leeconnos.ui.components.topbar.AppTopBarPrincipal
import cl.bootcamp.leeconnos.ui.screens.screendata.SecondaryRoutes
import cl.bootcamp.leeconnos.utils.TamanoValoracion

@Composable
fun ResenasScreen(
    onNavigateBack: () -> Unit
) {

    Scaffold(
        topBar = {

            Column {

                AppTopBarPrincipal(
                    navigationBack = true,
                    onNavigateBack = onNavigateBack,
                    buscador = false,
                    listaDeseados = false,
                    carrito = false
                )
            }
        },

        contentWindowInsets = WindowInsets.systemBars

    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {

            item {

                EncabezadoValoracionResena(
                    calificacion = "4.5",
                    //modifier = ,
                    tamano = TamanoValoracion.PEQUENO
                )
            }
        }
    }
}