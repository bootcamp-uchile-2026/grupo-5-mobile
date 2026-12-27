package cl.bootcamp.leeconnos.ui.components.detalles

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.ui.components.ReproductorYoutube
import cl.bootcamp.leeconnos.utils.extraerYoutubeVideoId

@Composable
fun RecomendacionVideo(
    videoUrl: String?,
    nombreLibrero: String,
    mood: String,
    mensajeResena: String
) {

    val videoId = remember(videoUrl) { extraerYoutubeVideoId(videoUrl) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp)
        ) {
            Text(
                text = "Recomendación LeeConNos",
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 4.dp)
            )

            Text(
                text = "Por $nombreLibrero",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.Light,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }

        if (videoId != null) {

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(color = MaterialTheme.colorScheme.secondary)
                    .padding(horizontal = 32.dp)
            ) {
                //Este box debería ser el video

                ReproductorYoutube(
                    videoId = videoId
                )

//            Box(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(163.dp)
//                    .background(
//                        color = MaterialTheme.colorScheme.primary,
//                        shape = MaterialTheme.shapes.extraLarge
//                        )
//            )
            }
        }

        Text(
            text = "Mood: $mood",
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(horizontal = 32.dp)
                .padding(top = 24.dp, bottom = 12.dp)
        )

        Text(
            text = mensajeResena,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Light,
            modifier = Modifier
                .padding(horizontal = 32.dp)
        )
    }
}