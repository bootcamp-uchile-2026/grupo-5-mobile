package cl.bootcamp.leeconnos.ui.components.topbar

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.ui.components.campostexto.Buscador

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBarPrincipal(
    //Todos los parámetros son opcionales para que sea reutilizable en todas las pantallas (menos en las que tienen título con texto y no buscador)
    modifier: Modifier = Modifier,
    navigationBack: Boolean = true,
    onNavigateBack: () -> Unit = {},
    titulo: String? = null,
    buscador: Boolean = true,
    textoBusqueda: String = "",
    placeHolderBuscador: String = "",
    onTextoBusquedaChange: (String) -> Unit = {},
    listaDeseados: Boolean = true,
    carrito: Boolean = true,
    cantidadItems: () -> Int = {0},
    onNavigateTo: (String) -> Unit = {}
){

    CenterAlignedTopAppBar(

        title = {

            if (buscador) {
                Buscador(
                    valor = textoBusqueda,
                    placeholder = placeHolderBuscador,
                    onValueChange = onTextoBusquedaChange,
                    onBuscarClick = {},
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(max = 50.dp)
                        .padding(horizontal = 8.dp)
                )

            } else if (titulo != null) {
                Text(
                    text = titulo,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        },

        navigationIcon = {
            if (navigationBack) {
                NavigationArrowBack(
                    onNavigateBack = onNavigateBack
                )
            }
        },

        actions = {

            if (listaDeseados)
                NavigationListaDeseados(onNavigateTo)

            if (carrito)
                NavigationCarrito(
                    cantidadItems = cantidadItems,
                    onNavigateTo = onNavigateTo
                )
        },

        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.surface,
            titleContentColor = MaterialTheme.colorScheme.onSurface,
            actionIconContentColor = MaterialTheme.colorScheme.onSurface,
            navigationIconContentColor = MaterialTheme.colorScheme.onSurface
        ),

        modifier = modifier
    )
}