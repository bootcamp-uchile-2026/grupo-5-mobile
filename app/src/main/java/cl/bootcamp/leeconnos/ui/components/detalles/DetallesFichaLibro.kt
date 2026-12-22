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
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.data.modelos.Libro

@Composable
fun DetallesFichaLibro(
    libro: Libro
) {

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.Start,
        modifier = Modifier.fillMaxWidth()
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp)
        ) {
            Text(
                text = "$${libro.precio}",
                style = MaterialTheme.typography.titleLarge
            )

            if (libro.enOferta) {

                Column {

                    Text(
                        text = "$${libro.precioAnterior}",
                        style = MaterialTheme.typography.bodySmall,
                        fontWeight = FontWeight.Light,
                        textDecoration = TextDecoration.LineThrough
                    )

                    Text(
                        text = "${libro.descuentoPorcentaje}% dcto",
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
        }

        CaracteristicaFichaProducto(
            concepto = "Editorial:",
            definicion = libro.editorial
        )

        CaracteristicaFichaProducto(
            concepto = "Encuadernación:",
            definicion = libro.encuadernacion
        )

        CaracteristicaFichaProducto(
            concepto = "N° Páginas:",
            definicion = "${libro.paginas}"
        )

        CaracteristicaFichaProducto(
            concepto = "Dimensiones:",
            definicion = libro.dimensiones
        )
    }
}