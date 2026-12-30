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
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.R
import cl.bootcamp.leeconnos.ui.theme.AppSecondaryFontFamily
import cl.bootcamp.leeconnos.ui.theme.LocalExtendedColors
import cl.bootcamp.leeconnos.utils.TamanoValoracion

@Composable
fun EncabezadoValoracionResena(
    calificacion: String,
    modifier: Modifier = Modifier,
    tamano: TamanoValoracion = TamanoValoracion.GRANDE
){
    val estiloTexto = tamano.obtenerEstilo(MaterialTheme.typography)

    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Center,
        modifier = modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_planta_izquierda_resena),
            contentDescription = null,
            modifier = Modifier.size(width = tamano.anchoPlanta, height = tamano.altoPlanta)

        )

        TextoCalificacionResenaGradiente(
            calificacion = calificacion,
            style = estiloTexto,
            grosorBorde = tamano.grosorBorde,
            offsetSombra = tamano.sombra,
            blurSombra = tamano.sombra
        )

        Image(
            painter = painterResource(id = R.drawable.ic_planta_derecha_resena),
            contentDescription = null,
            modifier = Modifier.size(width = tamano.anchoPlanta, height = tamano.altoPlanta)
        )
    }
}