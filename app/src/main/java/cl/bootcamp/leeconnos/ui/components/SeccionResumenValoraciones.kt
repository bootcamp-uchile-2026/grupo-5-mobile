package cl.bootcamp.leeconnos.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.R

@Composable
fun SeccionResumenValoraciones(
    distribucion: Map<String, Int>,
    totalResenas: Int,
    modifier: Modifier = Modifier,
    // TODO: Reemplazar cuando el backend envíe métricas por categoría
    calificacionTrama: String = "5.0",
    calificacionEscritura: String = "5.0",
    calificacionRitmo: String = "5.0"
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
            .padding(vertical = 16.dp),
        verticalAlignment = Alignment.Top
    ) {

        Column(
            modifier = Modifier
                .weight(1.3f)
                .padding(end = 8.dp)
        ) {
            Text(
                text = "Valoración\ngeneral",
                style = MaterialTheme.typography.labelMedium,
                fontWeight = FontWeight.Medium,
                minLines = 2,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(12.dp))

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                (5 downTo 1).forEach { estrella ->
                    val cantidadEstrella = distribucion[estrella.toString()] ?: 0
                    val progreso = if (totalResenas > 0) {
                        cantidadEstrella.toFloat() / totalResenas.toFloat()
                    } else {
                        0f
                    }

                    BarraDistribucionCalificacion(
                        numero = estrella,
                        progreso = progreso
                    )
                }
            }
        }

        VerticalDivider(
            modifier = Modifier
                .fillMaxHeight()
                .padding(horizontal = 8.dp),
            color = MaterialTheme.colorScheme.outlineVariant
        )

        ColumnaCategoriaValoracion(
            titulo = "Trama /\nContenido",
            calificacion = calificacionTrama,
            icono = R.drawable.ic_catalogo,
            contentDescription = "Trama y contenido",
            modifier = Modifier
                .weight(1f)
                //.padding(horizontal = 8.dp)
        )

        VerticalDivider(
            modifier = Modifier
                .fillMaxHeight()
                .padding(horizontal = 8.dp),
            color = MaterialTheme.colorScheme.outlineVariant
        )

        ColumnaCategoriaValoracion(
            titulo = "Escritura",
            calificacion = calificacionEscritura,
            icono = R.drawable.ic_descubre,
            contentDescription = "Escritura",
            modifier = Modifier
                .weight(1f)
                //.padding(horizontal = 6.dp)
        )

        VerticalDivider(
            modifier = Modifier
                .fillMaxHeight()
                .padding(horizontal = 8.dp),
            color = MaterialTheme.colorScheme.outlineVariant
        )

        ColumnaCategoriaValoracion(
            titulo = "Ritmo",
            calificacion = calificacionRitmo,
            icono = R.drawable.ic_wind,
            contentDescription = "Ritmo",
            modifier = Modifier
                .weight(1f)
                //.padding(start = 6.dp)
        )
    }
}