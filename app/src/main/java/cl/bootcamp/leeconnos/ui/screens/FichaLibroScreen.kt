package cl.bootcamp.leeconnos.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.R
import cl.bootcamp.leeconnos.data.modelos.AutorResena
import cl.bootcamp.leeconnos.data.modelos.Resena
import cl.bootcamp.leeconnos.ui.components.ResenaLibrero
import cl.bootcamp.leeconnos.ui.components.SeccionResenas
import cl.bootcamp.leeconnos.ui.components.botones.BotonIconoDeseados
import cl.bootcamp.leeconnos.ui.components.botones.BotonPrincipal
import cl.bootcamp.leeconnos.ui.components.bottombar.BottomBarSecundario
import cl.bootcamp.leeconnos.ui.components.desplegables.DesplegableFichaLibro
import cl.bootcamp.leeconnos.ui.components.detalles.DetalleFichaLibro
import cl.bootcamp.leeconnos.ui.components.detalles.RecomendacionVideo
import cl.bootcamp.leeconnos.ui.components.imagenes.ImagenFichaLibro
import cl.bootcamp.leeconnos.ui.components.topbar.AppTopBarPrincipal
import cl.bootcamp.leeconnos.viewmodel.FichaLibroViewModel
import cl.bootcamp.leeconnos.viewmodel.MainViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun FichaLibroScreen(
    mainViewModel: MainViewModel,
    onNavigateTo: (String) -> Unit,
    onNavigateBack: () -> Unit
) {

    val fichaLibroViewModel: FichaLibroViewModel = koinViewModel()

    val uiState by fichaLibroViewModel.uiState.collectAsState()
    val filtroTipo by fichaLibroViewModel.filtroTipo.collectAsState()

    val libro by mainViewModel.libroSeleccionado.collectAsState()
    val listaItems by mainViewModel.itemsListaDeseados.collectAsState()
    val itemsCarrito by mainViewModel.itemsCarrito.collectAsState()

    LaunchedEffect(libro?.id) {

        libro?.id?.let { libroId ->
            fichaLibroViewModel.cargarResenas(libroId = libroId, tipo = null)
        }
    }

    Scaffold(

        topBar = {

            AppTopBarPrincipal(
                buscador = false,
                cantidadItems = { itemsCarrito.sumOf { it.cantidad } },
                onNavigateBack = onNavigateBack,
                onNavigateTo = onNavigateTo
            )
        },

        bottomBar = {

            BottomBarSecundario(
                content = {
                    BotonPrincipal(
                        textoBtn = "Agregar al carrito",
                        iconoIzquierda = R.drawable.ic_carrito,
                        onClick = {

                            if (libro != null) {
                                mainViewModel.agregarItemCarrito(libro!!)
                            }
                        },
                        modifier = Modifier.padding(horizontal = 16.dp),
                        textStyle = MaterialTheme.typography.bodyMedium,
                        contentPadding = PaddingValues(vertical = 12.dp)
                    )
                }
            )
        },

        ) { paddingValues ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {

            libro?.let { libroSeguro ->

                val esDeseado = listaItems.any { it.id == libroSeguro.id }

                LazyColumn(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxSize(),
                ) {

                    item {

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 300.dp)
                        ) {
                            ImagenFichaLibro(
                                imagen = libroSeguro.portadaUrl,
                                contentDescription = libroSeguro.titulo
                            )

                            BotonIconoDeseados(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(end = 16.dp, bottom = 16.dp),
                                estaEnListaDeseados = esDeseado,
                                buttonSize = 64.dp,
                                iconSize = 32.dp,
                                onClick = {

                                    if (esDeseado) {
                                        mainViewModel.eliminarItemListaDeseados(libroSeguro.id)

                                    } else {
                                        mainViewModel.agregarItemListaDeseados(libroSeguro)
                                    }
                                }
                            )
                        }


                        Spacer(modifier = Modifier.height(68.dp))
                    }

                    item {

                        DetalleFichaLibro(
                            libro = libroSeguro,
                        )
                    }

                    item {
                        HorizontalDivider(modifier = Modifier
                            .padding(top = 38.dp, bottom = 12.dp)
                            .padding(horizontal = 16.dp)
                        )

                        DesplegableFichaLibro(
                            texto = "Descripción",
                            contenidoDesplegable = {

                                Text(
                                    text = libroSeguro.descripcion,
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = FontWeight.Light
                                )
                            }
                        )

                        HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))

                        //TODO: Vienen con las reseñas, falta implementar endpoint
                        DesplegableFichaLibro(
                            texto = "Te recomendamos este libro porque..(${0} reseñas)",
                            contenidoDesplegable = {

                                ResenaLibrero()
                            }
                        )

                        HorizontalDivider(modifier = Modifier.padding(vertical = 34.dp))
                    }

                    item {

                        RecomendacionVideo(
                            mood = "oscuro, sensorial e inquietante",
                            mensajeResena = "El perfume te mete en la mente de un personaje tan fascinante como perturbador. Una historia de obsesión, crimen y deseo, donde los olores tienen tanto peso como los propios personajes"
                        )

                        HorizontalDivider(modifier = Modifier
                            .padding(horizontal = 16.dp)
                            .padding(top = 46.dp, bottom = 16.dp)
                        )
                    }

                    item {

                        //Falta esto a hifi y luego a implementar viewmodel
                        SeccionResenas(
                            resena = Resena(
                                id = "1",
                                autor = AutorResena(
                                    id = "1",
                                    nombre = "Daniela S.",
                                    avatarUrl = "",
                                    rol = "CLIENTE"
                                ),
                                tipo = "LECTOR",
                                calificacion = 5,
                                titulo = "",
                                comentario = "Excelente libro, la película le hace honor a la historia original, recomendable.",
                                verificada = true,
                                fecha = "",
                                creadoEn = "",
                                actualizadoEn = "",
                                usuarioId = "",
                                libroId = ""
                            ),
                            onNavigateTo = onNavigateTo,
                            cantidadResenas = 34
                        )
                    }
                }
            }
        }
    }
}