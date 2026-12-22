package cl.bootcamp.leeconnos.ui.components.imagenes

import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.R
import coil.compose.AsyncImage
import coil.request.ImageRequest

@Composable
fun ImagenEtiquetaLibrero(
    imagen: String,
    contentDescription: String,
    modifier: Modifier = Modifier,
    tamanoImagen: Dp = 24.dp
) {

    AsyncImage(
        model = ImageRequest.Builder(LocalContext.current)
            .data(imagen)
            .crossfade(true)
            .build(),
        contentDescription = contentDescription,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(tamanoImagen)
            .clip(CircleShape),
        placeholder = painterResource(id = R.drawable.fondo_transparente),
        error = painterResource(id = R.drawable.fondo_transparente)
    )
}