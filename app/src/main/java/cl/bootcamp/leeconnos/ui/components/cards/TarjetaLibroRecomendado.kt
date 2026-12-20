package cl.bootcamp.leeconnos.ui.components.cards

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.R
import cl.bootcamp.leeconnos.data.modelos.Libro
import cl.bootcamp.leeconnos.ui.components.detalles.DetalleTarjetaLibroRecomendado
import cl.bootcamp.leeconnos.ui.components.detalles.EtiquetaLibrero
import cl.bootcamp.leeconnos.ui.components.imagenes.ImagenTarjetaLibroRecomendado

@Composable
fun TarjetaLibroRecomendado(
    libro: Libro,
    onCardClick: () -> Unit
){

    Box {

        Card(
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.onSurface
            ),
            shape = MaterialTheme.shapes.medium,
            modifier = Modifier
                .width(155.dp)
                .height(192.dp),
            onClick = { onCardClick() }
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {

                ImagenTarjetaLibroRecomendado(
                    imagen = libro.portadaUrl,
                    contentDescription = libro.titulo,
                    modifier = Modifier.weight(1f)
                )

                DetalleTarjetaLibroRecomendado(
                    titulo = libro.titulo,
                    autor = libro.autor,
                    valoracion = libro.calificacion,
                    cantidadOpiniones = libro.cantidadOpiniones,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        EtiquetaLibrero(
            nombre = "Gregorio S.",
            foto = "",
            modifier = Modifier.align(Alignment.TopStart)
        )
    }
}