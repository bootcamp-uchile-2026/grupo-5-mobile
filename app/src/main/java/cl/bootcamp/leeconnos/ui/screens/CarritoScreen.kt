package cl.bootcamp.leeconnos.ui.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.data.modelos.Libro
import cl.bootcamp.leeconnos.ui.components.AlertaConfirmacion
import cl.bootcamp.leeconnos.ui.components.bottombar.BottomBarDetalleCarrito
import cl.bootcamp.leeconnos.ui.components.bottombar.BottomBarSecundario
import cl.bootcamp.leeconnos.ui.components.carruseles.CantidadItems
import cl.bootcamp.leeconnos.ui.components.carruseles.ItemCarrito
import cl.bootcamp.leeconnos.ui.components.topbar.AppTopBarPrincipal
import cl.bootcamp.leeconnos.ui.screens.screendata.SecondaryRoutes
import cl.bootcamp.leeconnos.viewmodel.MainViewModel

@Composable
fun CarritoScreen(
    mainViewModel: MainViewModel,
    onNavigateBack: () -> Unit,
    onNavigateTo: (String) -> Unit
){

    var libroAEliminar by remember { mutableStateOf<Libro?>(null) }
    val itemsCarrito by mainViewModel.itemsCarrito.collectAsState()

    val ahorroCompra by mainViewModel.ahorroCompra.collectAsState()
    val totalCompra by mainViewModel.totalCompra.collectAsState()

    Scaffold(
        topBar = {

            Column {
                AppTopBarPrincipal(
                    onNavigateBack = onNavigateBack,
                    titulo = SecondaryRoutes.Carrito.title,
                    buscador = false,
                    listaDeseados = false,
                    carrito = false,
                )

                HorizontalDivider()
            }
        },

        bottomBar = {

            BottomBarSecundario(
                content = {
                    BottomBarDetalleCarrito(
                        textoBtn = "Comprar",
                        ahorro = ahorroCompra,
                        total = totalCompra,
                        puedeNavegar = itemsCarrito.isNotEmpty(),
                        onNavigateToCheckout = onNavigateTo
                    )
                }
            )
        },

        contentWindowInsets = WindowInsets.systemBars

    ) { paddingValues ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues = paddingValues)
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            item {

                CantidadItems(
                    cantidadItems = { itemsCarrito.sumOf { it.cantidad } },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 4.dp)
                        .padding(vertical = 24.dp)
                )
            }


            items(itemsCarrito) { libro ->

                ItemCarrito(
                    libro = libro,
                    onDeleteClick = {
                        libroAEliminar = libro
                    },
                    onIncrease = {

                        if(libro.cantidad < 99){
                            mainViewModel.aumentarCantidadItemCarrito(libro)
                        }
                    },
                    onDecrease = {

                        if (libro.cantidad > 1) {

                            mainViewModel.disminuirCantidadItemCarrito(libro)

                        } else {
                            libroAEliminar = libro
                        }
                    }
                )

                Spacer(modifier = Modifier.height(32.dp))
            }
        }
    }

    libroAEliminar?.let { libro ->


        AlertaConfirmacion(
            mensaje = "¿Seguro que quieres eliminar este artículo?",
            textoBtnConfirmar = "Sí",
            textoBtnCancelar = "No",
            onCancelar = {
                libroAEliminar = null
            },
            onConfirmar = {

                mainViewModel.eliminarItemCarrito(libroId = libro.id)

                libroAEliminar = null
            }
        )
    }
}