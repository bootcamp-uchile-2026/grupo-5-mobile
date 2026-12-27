package cl.bootcamp.leeconnos.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.R
import cl.bootcamp.leeconnos.ui.theme.AppSecondaryFontFamily
import cl.bootcamp.leeconnos.ui.theme.LocalExtendedColors

@Composable
fun EncabezadoValoracionResena(
    calificacion: String
){

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_planta_izquierda_resena),
            contentDescription = null,
            modifier = Modifier
                .padding(top = 26.dp)
                .height(97.dp)
                .width(59.dp)
        )

        TextoCalificacionResenaGradiente(
            resena = calificacion
        )

        Image(
            painter = painterResource(id = R.drawable.ic_planta_derecha_resena),
            contentDescription = null,
            modifier = Modifier
                .padding(top = 26.dp)
                .height(97.dp)
                .width(59.dp)
        )
    }
}