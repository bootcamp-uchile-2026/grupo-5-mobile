package cl.bootcamp.leeconnos.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PaintingStyle.Companion.Stroke
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.ui.theme.AppSecondaryFontFamily
import cl.bootcamp.leeconnos.ui.theme.LocalExtendedColors

@Composable
fun TextoCalificacionResenaGradiente(
    resena: String,
    modifier: Modifier = Modifier
) {

    val extendedColors = LocalExtendedColors.current
    val density = LocalDensity.current

    val gradienteRelleno = Brush.verticalGradient(
        colors = listOf(
            extendedColors.gradienteCalificacionResenaArriba,
            extendedColors.gradienteCalificacionResenaAbajo
        )
    )

    val gradienteBorde = Brush.verticalGradient(
        colors = listOf(
            extendedColors.gradienteBordeExtremo,
            extendedColors.gradienteBordeCentro,
            extendedColors.gradienteBordeExtremo
        )
    )

    val grosorBordePx = with(density) { 2.dp.toPx() }
    val offsetSombraPx = with(density) { 4.dp.toPx() }
    val blurSombraPx = with(density) { 4.dp.toPx() }

    val estiloBase = MaterialTheme.typography.displayLarge.copy(
        fontFamily = AppSecondaryFontFamily
    )

    Box(
        modifier = modifier
            .padding(horizontal = 12.dp, vertical = 6.dp)
    ) {

        Text(
            text = resena,
            style = estiloBase.copy(
                color = extendedColors.gradienteCalificacionResenaAbajo,
                shadow = Shadow(
                    color = Color.Black.copy(alpha = 0.25f),
                    offset = Offset(0f, offsetSombraPx),
                    blurRadius = blurSombraPx
                )
            )
        )

        Text(
            text = resena,
            style = estiloBase.copy(
                brush = gradienteBorde,
                drawStyle = Stroke(
                    width = grosorBordePx
                )
            )
        )

        Text(
            text = resena,
            style = estiloBase.copy(
                brush = gradienteRelleno
            )
        )
    }
}