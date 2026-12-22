package cl.bootcamp.leeconnos.ui.components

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
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.ui.components.detalles.EstrellasValoracion
import cl.bootcamp.leeconnos.ui.components.imagenes.ImagenEtiquetaLibrero

@Composable
fun ResenaLibrero() {

    Column (
        modifier = Modifier
            .fillMaxWidth()
    ) {

        //TODO: Esto después es un foreach por cada reseña de librero + espacio vertical entre reseñas 64.dp
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 42.dp, bottom = 10.dp)
        ) {

            ImagenEtiquetaLibrero(
                imagen = "",
                contentDescription = "",
                tamanoImagen = 72.dp
            )

            Column {
                Text(
                    text = "Nombre Librero",
                    style = MaterialTheme.typography.bodySmall,
                    fontWeight = FontWeight.SemiBold
                )

                Text(
                    text = "Localidad Librero",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Light,
                    modifier = Modifier.padding(vertical = 4.dp)
                )

                Text(
                    text = "Cantidad reseñas",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Light
                )
            }
        }

        EstrellasValoracion(
            valoracion = 0f,
            texto = "Hace 5 días",
            modifier = Modifier
                .padding(end = 4.dp)
        )

        Text(
            text = "Reseña del Librero",
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Light,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}