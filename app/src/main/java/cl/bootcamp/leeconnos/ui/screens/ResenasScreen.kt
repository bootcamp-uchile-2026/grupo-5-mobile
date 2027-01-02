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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.ui.components.EncabezadoValoracionResena
import cl.bootcamp.leeconnos.ui.components.SeccionResumenValoraciones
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

                Text(
                    text = "Favorito entre lectores", //TODO: No hay atributo para esto
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .padding(bottom = 12.dp),
                    color = MaterialTheme.colorScheme.primary
                )

                Text(
                    text = "Este libro está en el 5% de los mejores valorados según las reseñas de confiabilidad", //TODO: No hay atributo para esto
                    style = MaterialTheme.typography.bodySmall,
                    textAlign = TextAlign.Center,
                    maxLines = 3,
                    modifier = Modifier
                        .padding(horizontal = 16.dp)
                        .padding(bottom = 16.dp)
                )
            }

            item {

                SeccionResumenValoraciones(
                    distribucion = emptyMap(),
                    totalResenas = 0,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            item {

                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 38.dp)
                ) {

                    Text(
                        text = "34 reseñas",
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold
                    )


                }
            }
        }
    }
}