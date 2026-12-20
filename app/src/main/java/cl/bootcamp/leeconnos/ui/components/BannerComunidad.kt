package cl.bootcamp.leeconnos.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.R
import cl.bootcamp.leeconnos.ui.theme.AppSecondaryFontFamily
import cl.bootcamp.leeconnos.ui.theme.LocalExtendedColors

@Composable
fun BannerComunidad(
    titulo: String,
    descripcion: String,
    imagen: String
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .height(176.dp)
            .background(color = LocalExtendedColors.current.bgBannerComunidad)
    ) {

        Column(
            modifier = Modifier
                .weight(.6f)
                .padding(horizontal = 16.dp)
        ) {

            Text(
                text = titulo,
                fontFamily = AppSecondaryFontFamily,
                style = MaterialTheme.typography.bodyLarge,
                modifier = Modifier.padding(bottom = 16.dp),
                color = LocalExtendedColors.current.onBgBannerComunidad
            )

            Text(
                text = "Comparte reseñas y descubre recomendaciones de la comunidad",
                style = MaterialTheme.typography.labelMedium,
                color = LocalExtendedColors.current.onBgBannerComunidad,
                modifier = Modifier.width(157.dp)
            )
        }

        Column(
            modifier = Modifier
                .width(8.dp)
                .fillMaxHeight()
        ) {
            Box(modifier = Modifier.weight(1f).fillMaxWidth().background(MaterialTheme.colorScheme.tertiary))
            Box(modifier = Modifier.weight(1f).fillMaxWidth().background(MaterialTheme.colorScheme.secondary))
            Box(modifier = Modifier.weight(1f).fillMaxWidth().background(MaterialTheme.colorScheme.primary))
        }

        Image(
            painter = painterResource(id = R.drawable.imagen_banner_comunidad),
            contentDescription = "Foto de comunidad",
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .weight(.4f)
                .fillMaxHeight()
        )
    }
}