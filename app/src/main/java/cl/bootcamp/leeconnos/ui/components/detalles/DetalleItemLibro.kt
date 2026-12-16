package cl.bootcamp.leeconnos.ui.components.detalles

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.utils.formatoPesos

@Composable
fun DetalleItemLibro(
    titulo: String,
    autor: String,
    precio: Int,
    tieneOferta: Boolean,
    precioAnterior: Int
){

    Column(
        modifier = Modifier
            .heightIn(min = 72.dp)
    ) {
        Text(
            text = titulo,
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.padding(bottom = 4.dp)
        )

        Text(
            text = autor,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Light,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis
        )
    }

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 12.dp)
    ){
        Text(
            text = precio.formatoPesos(),
            style = MaterialTheme.typography.bodyLarge,
        )

        if(tieneOferta) {

            Text(
                text = precioAnterior.formatoPesos(),
                style = MaterialTheme.typography.labelSmall,
                fontWeight = FontWeight.Light,
                textDecoration = TextDecoration.LineThrough
            )
        }
    }
}