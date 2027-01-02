package cl.bootcamp.leeconnos.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.data.modelos.Resena
import cl.bootcamp.leeconnos.ui.components.detalles.EstrellasValoracion
import cl.bootcamp.leeconnos.ui.components.imagenes.ImagenEtiquetaLibrero
import cl.bootcamp.leeconnos.utils.aTiempoTranscurrido

@Composable
fun ResenaLibrero(
    resena: Resena,
    tamanoImagen: Dp = 72.dp,
    cantidadResenas: String? = "(56 reseñas)"
) {

    Column (
        modifier = Modifier
            .fillMaxWidth()
    ) {

        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 42.dp, bottom = 10.dp)
        ) {

            ImagenEtiquetaLibrero(
                imagen = resena.autor.avatarUrl,
                contentDescription = "",
                tamanoImagen = tamanoImagen
            )

            Column(
                verticalArrangement = Arrangement.Center
            ){
                Text(
                    text = resena.autor.nombre,
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = "Santiago, Chile", //TODO: Endpoint no trae localidad
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Light,
                    modifier = Modifier.padding(vertical = 4.dp)
                )

                if (cantidadResenas != null) {
                    Text(
                        text = cantidadResenas, //TODO: Endpoint no trae total de reseñas de x librero
                        style = MaterialTheme.typography.labelMedium,
                        fontWeight = FontWeight.Light
                    )
                }
            }
        }

        EstrellasValoracion(
            valoracion = resena.calificacion.toFloat(),
            texto = resena.actualizadoEn.aTiempoTranscurrido(),
            modifier = Modifier
                .size(14.dp)
                .padding(end = 4.dp)
        )

        Text(
            text = resena.comentario,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Light,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}