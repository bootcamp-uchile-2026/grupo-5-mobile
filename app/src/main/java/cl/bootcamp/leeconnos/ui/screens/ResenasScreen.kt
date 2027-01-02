package cl.bootcamp.leeconnos.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import cl.bootcamp.leeconnos.data.modelos.AutorResena
import cl.bootcamp.leeconnos.data.modelos.Resena
import cl.bootcamp.leeconnos.ui.components.EncabezadoValoracionResena
import cl.bootcamp.leeconnos.ui.components.ResenaLibrero
import cl.bootcamp.leeconnos.ui.components.SeccionResumenValoraciones
import cl.bootcamp.leeconnos.ui.components.SelectorOrdenResenas
import cl.bootcamp.leeconnos.ui.components.TextoCalificacionResenaGradiente
import cl.bootcamp.leeconnos.ui.components.dialogos.DialogoResenas
import cl.bootcamp.leeconnos.ui.components.topbar.AppTopBarPrincipal
import cl.bootcamp.leeconnos.ui.screens.screendata.SecondaryRoutes
import cl.bootcamp.leeconnos.utils.TamanoValoracion
import cl.bootcamp.leeconnos.viewmodel.ResenasViewModel
import cl.bootcamp.leeconnos.viewmodel.TodasResenasUiState
import org.koin.androidx.compose.koinViewModel

@Composable
fun ResenasScreen(
    onNavigateBack: () -> Unit
) {

    val resenasViewModel: ResenasViewModel = koinViewModel()
    val uiState by resenasViewModel.uiState.collectAsState()

    var mostrarDialogo by remember { mutableStateOf(false) }
    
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

        when (val estadoActual = uiState) {
            is TodasResenasUiState.Loading -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }

            is TodasResenasUiState.Error -> {
                Box(
                    modifier = Modifier.fillMaxSize().padding(paddingValues),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = estadoActual.mensaje, color = MaterialTheme.colorScheme.error)
                }
            }

            is TodasResenasUiState.Success -> {

                val resumen = estadoActual.resumen
                val listaResenas = estadoActual.resenas

                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(horizontal = 16.dp)
                        .padding(bottom = 24.dp)
                ) {

                    item {

                        EncabezadoValoracionResena(
                            calificacion = resumen?.promedio?.toString() ?: "",
                            tamano = TamanoValoracion.PEQUENO
                        )

                        Text(
                            text = "Favorito entre lectores", //TODO: No hay atributo para esto
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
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
                            distribucion = resumen?.distribucion ?: emptyMap(),
                            totalResenas = estadoActual.totalResenas,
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
                                text = "${estadoActual.totalResenas} reseñas",
                                style = MaterialTheme.typography.bodyLarge,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(start = 8.dp)
                            )

                            SelectorOrdenResenas(
                                textoSeleccionado = "Más recientes",
                                onClick = { mostrarDialogo = true }
                            )
                        }

                        Text(
                            text = "¿Cómo funcionan las reseñas?",
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Light,
                            textDecoration = TextDecoration.Underline,
                            modifier = Modifier.padding(top = 28.dp)
                        )
                    }

                    items(listaResenas) { resena ->
                        ResenaLibrero(
                            resena = resena,
                            tamanoImagen = 48.dp,
                            cantidadResenas = null
                        )
                    }
                }
            }
        }
    }
    
    if (mostrarDialogo) {

        Dialog(
            onDismissRequest = { mostrarDialogo = false }
        ) {
            DialogoResenas(
                onDismiss = { mostrarDialogo = false }
            )
        }
    }
}