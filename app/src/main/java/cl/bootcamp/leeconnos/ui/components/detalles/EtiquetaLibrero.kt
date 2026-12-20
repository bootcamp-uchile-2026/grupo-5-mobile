package cl.bootcamp.leeconnos.ui.components.detalles

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.ui.components.imagenes.ImagenEtiquetaLibrero

@Composable
fun EtiquetaLibrero(
    nombre: String,
    foto: String,
    modifier: Modifier
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .offset(x = 2.5.dp, y = 2.5.dp)
            .clip(shape = MaterialTheme.shapes.extraLarge)
            .background(color = MaterialTheme.colorScheme.surface)
            .padding(top = 2.dp, bottom = 2.dp, start = 2.dp, end = 8.dp)
    ) {

        ImagenEtiquetaLibrero(
            imagen = foto,
            contentDescription = ""
        )

        Spacer(modifier = Modifier.width(6.dp))

        Text(
            text = nombre,
            style = MaterialTheme.typography.labelSmall
        )
    }
}