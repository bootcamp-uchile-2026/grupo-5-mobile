package cl.bootcamp.leeconnos.ui.components.dialogos

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.R
import cl.bootcamp.leeconnos.ui.theme.AppSecondaryFontFamily
import cl.bootcamp.leeconnos.ui.theme.LocalExtendedColors

@Composable
fun TituloDialogoGenero(
    titulo: String,
    imagen: Int,
    contentDescription: String,
    onCerrarClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {

        Image(
            painter = painterResource(id = imagen),
            contentDescription = contentDescription,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(32.dp)
                .border(1.dp, LocalExtendedColors.current.bgIconoCerrarDialogoGeneros, CircleShape)
                .clip(CircleShape)
        )

        Text(
            text = titulo,
            style = MaterialTheme.typography.bodyLarge,
            color = LocalExtendedColors.current.onBgBannerComunidad,
            textAlign = TextAlign.Start,
            fontFamily = AppSecondaryFontFamily,
            modifier = Modifier
                .weight(1f)
                .padding(start = 10.dp)
        )

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(28.dp)
                .clip(shape = CircleShape)
                .background(color = LocalExtendedColors.current.bgIconoCerrarDialogoGeneros)
                .clickable { onCerrarClick() }
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_close_x),
                contentDescription = "Cerrar",
                tint = LocalExtendedColors.current.onBgBannerComunidad,
                modifier = Modifier.size(13.dp)
            )
        }
    }
}