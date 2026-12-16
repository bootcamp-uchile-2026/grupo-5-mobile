package cl.bootcamp.leeconnos.ui.components.carruseles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.R
import cl.bootcamp.leeconnos.data.modelos.Libro
import cl.bootcamp.leeconnos.ui.components.detalles.DetalleItemCarrito
import cl.bootcamp.leeconnos.ui.components.imagenes.ImagenItem

@Composable
fun ItemCarrito(
    libro: Libro,
    onDeleteClick: () -> Unit,
    onIncrease: () -> Unit,
    onDecrease: () -> Unit
){

    Row(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {

        ImagenItem(
            imagen = libro.portadaUrl,
            modifier = Modifier
                .width(103.dp)
                .fillMaxHeight()
        )

        DetalleItemCarrito(
            libro = libro,
            modifier = Modifier.weight(1f),
            onIncrease = onIncrease,
            onDecrease = onDecrease
        )

        IconButton(
            onClick = {
                onDeleteClick()
            }
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_basurero),
                contentDescription = "Eliminar libro del carrito",
                modifier = Modifier.size(24.dp)
            )
        }
    }
}