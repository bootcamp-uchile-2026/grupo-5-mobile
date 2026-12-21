package cl.bootcamp.leeconnos.ui.components.detalles

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.data.modelos.Libro
import cl.bootcamp.leeconnos.utils.formatoPesos

@Composable
fun DetalleTarjetaLibro(
    libro: Libro
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 8.dp, end = 8.dp, top = 8.dp, bottom = 12.dp)
    ) {
        Text(
            text = libro.titulo,
            style = MaterialTheme.typography.bodySmall,
            minLines = 2,
            maxLines = 2,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .padding(bottom = 4.dp)
        )

        Text(
            text = libro.autor,
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Light,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .padding(bottom = 6.dp)
        )

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
        ){
            Text(
                text = libro.precio.formatoPesos(),
                style = MaterialTheme.typography.bodyMedium,
            )

            if (libro.enOferta) {

                Text(
                    text = "${libro.descuentoPorcentaje}% dcto.",
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier
                        .border(
                            width = 1.dp,
                            color = MaterialTheme.colorScheme.error,
                            shape = MaterialTheme.shapes.extraSmall
                        )
                        .padding(vertical = 2.dp, horizontal = 4.dp)
                )
            }
        }

        Text(
            text = if (libro.enOferta) libro.precioAnterior.formatoPesos() else "",
            style = MaterialTheme.typography.labelMedium,
            fontWeight = FontWeight.Light,
            textDecoration = TextDecoration.LineThrough
        )


        DetalleValoracionTarjetaLibro(
            valoracion = libro.calificacion,
            cantidadOpiniones = libro.cantidadOpiniones
        )
    }
}