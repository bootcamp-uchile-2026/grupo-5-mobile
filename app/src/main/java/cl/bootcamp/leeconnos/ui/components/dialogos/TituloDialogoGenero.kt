package cl.bootcamp.leeconnos.ui.components.dialogos

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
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
                .fillMaxWidth(.18f)
                .aspectRatio(1f)
                .border(1.dp, MaterialTheme.colorScheme.primaryContainer, CircleShape)
                .clip(CircleShape)
        )

        Text(
            text = titulo,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onPrimary,
            textAlign = TextAlign.Start,
            fontFamily = AppSecondaryFontFamily,
            modifier = Modifier
                .weight(.7f)
                .padding(start = 16.dp)
        )

        IconButton(
            onClick = { onCerrarClick() },
            modifier = Modifier
                .weight(.2f)
                .clip(shape = CircleShape)
                .background(color = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.ic_close_x),
                contentDescription = "Cerrar",
                tint = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}