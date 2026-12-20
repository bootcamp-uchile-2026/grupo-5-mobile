package cl.bootcamp.leeconnos.ui.screens

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import cl.bootcamp.leeconnos.data.mapeadores.toDataClassList
import cl.bootcamp.leeconnos.data.mapeadores.toRecomendacionDataClassList
import cl.bootcamp.leeconnos.ui.components.topbar.AppTopBarDefault
import cl.bootcamp.leeconnos.ui.components.BannerComunidad
import cl.bootcamp.leeconnos.ui.components.carruseles.CarruselLibros
import cl.bootcamp.leeconnos.ui.components.carruseles.CarruselLibrosRecomendados
import cl.bootcamp.leeconnos.ui.components.SeccionBienvenida
import cl.bootcamp.leeconnos.ui.components.bottombar.AppBottomBar
import cl.bootcamp.leeconnos.ui.screens.screendata.ScreenRoutes
import cl.bootcamp.leeconnos.ui.screens.screendata.SecondaryRoutes
import cl.bootcamp.leeconnos.viewmodel.HomeUiState
import cl.bootcamp.leeconnos.viewmodel.HomeViewModel
import cl.bootcamp.leeconnos.viewmodel.MainViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun HomeScreen(
    mainViewModel: MainViewModel,
    onNavigateBottomBar: (String) -> Unit,
    onNavigateTo: (String) -> Unit
){

    val homeViewModel: HomeViewModel = koinViewModel()

    val estadoUi by homeViewModel.uiState.collectAsState()
    val itemsCarrito by mainViewModel.itemsCarrito.collectAsState()
    val itemsListaDeseados by mainViewModel.itemsListaDeseados.collectAsState()

    val nombreUsuario by mainViewModel.nombreUsuario.collectAsState()

    Scaffold(
        topBar = {
            AppTopBarDefault(
                onNavigateTo = onNavigateTo,
                cantidadItems = { itemsCarrito.sumOf { it.cantidad } },
                placeHolderBuscador = "Busca tu libro aquí"
            )
        },

        bottomBar = {
            AppBottomBar(
                rutaActual = ScreenRoutes.HOME.route,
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
        ) {

            item {
                SeccionBienvenida(
                    nombre = nombreUsuario
                )

                Spacer(modifier = Modifier.height(36.dp))
            }

            when (val estadoActual = estadoUi) {

                is HomeUiState.Loading -> {

                    //TODO: Mejorar vista
                    item {
                        Text("Loading")
                    }
                }

                is HomeUiState.Error -> {

                    //TODO: Mejorar vista
                    item {
                        Text("Error")
                    }
                }

                is HomeUiState.Success -> {

                    val recomendadosLibreros = estadoActual.recomendadosLibreros
                    val masVendidos = estadoActual.masVendidos
                    val masComentados = estadoActual.masComentados
                    val nuevosLanzamientos = estadoActual.nuevosLanzamientos

                    item {

                        CarruselLibrosRecomendados(
                            titulo = "Recomendados de nuestros libreros",
                            libros = recomendadosLibreros.toRecomendacionDataClassList(),
                            onCardClick = { libro ->
                                mainViewModel.seleccionarLibro(libro = libro)
                                onNavigateTo(SecondaryRoutes.FichaLibro.route)
                            }
                        )

                        Spacer(modifier = Modifier.height(60.dp))
                    }

                    item {

                        BannerComunidad(
                            titulo = "Únete a nuestra comunidad lectora",
                            descripcion = "Comparte reseñas y descubre recomendaciones de la comunidad",
                            imagen = ""
                        )

                        Spacer(modifier = Modifier.height(64.dp))
                    }

                    item {

                        CarruselLibros(
                            titulo = "Más vendidos",
                            libros = masVendidos,
                            itemsDeseados = itemsListaDeseados,
                            onCardClick = { libro ->
                                mainViewModel.seleccionarLibro(libro)
                                onNavigateTo(SecondaryRoutes.FichaLibro.route)
                            },
                            onDeseadosClick = { libro, esDeseado ->

                                if (esDeseado) {
                                    mainViewModel.eliminarItemListaDeseados(libro.id)

                                } else {
                                    mainViewModel.agregarItemListaDeseados(libro)
                                }
                            }
                        )

                        Spacer(modifier = Modifier.height(64.dp))
                    }

                    item {

                        CarruselLibros(
                            titulo = "Más comentados por la comunidad",
                            libros = masComentados,
                            itemsDeseados = itemsListaDeseados,
                            onCardClick = { libro ->
                                mainViewModel.seleccionarLibro(libro)
                                onNavigateTo(SecondaryRoutes.FichaLibro.route)
                            },
                            onDeseadosClick = { libro, esDeseado ->

                                if (esDeseado) {
                                    mainViewModel.eliminarItemListaDeseados(libro.id)

                                } else {
                                    mainViewModel.agregarItemListaDeseados(libro)
                                }
                            }
                        )

                        Spacer(modifier = Modifier.height(64.dp))
                    }

                    item {

                        CarruselLibros(
                            titulo = "Nuevos lanzamientos",
                            libros = nuevosLanzamientos,
                            itemsDeseados = itemsListaDeseados,
                            onCardClick = { libro ->
                                mainViewModel.seleccionarLibro(libro)
                                onNavigateTo(SecondaryRoutes.FichaLibro.route)
                            },
                            onDeseadosClick = { libro, esDeseado ->

                                if (esDeseado) {
                                    mainViewModel.eliminarItemListaDeseados(libro.id)

                                } else {
                                    mainViewModel.agregarItemListaDeseados(libro)
                                }
                            }
                        )

                        Spacer(modifier = Modifier.height(64.dp))
                    }
                }
            }
        }
    }
}