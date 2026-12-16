package cl.bootcamp.leeconnos.ui.components.detalles

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.R

@Composable
fun SelectorCantidad(
    cantidad: Int,
    onDecrease: () -> Unit,
    onIncrease: () -> Unit
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline,
                shape = MaterialTheme.shapes.small
            )
            .padding(horizontal = 8.dp)
    ) {

        IconButton(
            onClick = {
                onDecrease()
            }
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_minus_2),
                contentDescription = "Disminuir cantidad"
            )
        }

        Text(
            text = "$cantidad",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        IconButton(
            onClick = {
                onIncrease()
            }
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_plus_2),
                contentDescription = "Aumentar cantidad"
            )
        }
    }
}