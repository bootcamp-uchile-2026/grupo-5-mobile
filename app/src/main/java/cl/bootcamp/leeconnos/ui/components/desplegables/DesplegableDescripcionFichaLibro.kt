package cl.bootcamp.leeconnos.ui.components.desplegables

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.R

@Composable
fun DesplegableFichaLibro(
    texto: String,
    activoPorDefecto: Boolean = false,
    contenidoDesplegable: @Composable () -> Unit
) {

    var expandido by remember { mutableStateOf(activoPorDefecto) }

    val rotacionFlecha by animateFloatAsState(
        targetValue = if (expandido) 180f else 0f,
        label = "rotacion_flecha"
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {

        Row(
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp)
                .clickable { expandido = !expandido }
        ) {
            Text(
                text = texto,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = FontWeight.Bold,
                maxLines = 2,
                modifier = Modifier.weight(8f)
            )

            Icon(
                painter = painterResource(id = R.drawable.ic_arrow_down),
                contentDescription = "Expandir",
                modifier = Modifier
                    .weight(2f)
                    .size(24.dp)
                    .rotate(rotacionFlecha)
            )
        }

        AnimatedVisibility(visible = expandido) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                contenidoDesplegable()
            }
        }
    }
}