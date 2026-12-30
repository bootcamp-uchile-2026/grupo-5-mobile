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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import cl.bootcamp.leeconnos.ui.theme.AppSecondaryFontFamily
import cl.bootcamp.leeconnos.ui.theme.LocalExtendedColors

@Composable
fun TextoCalificacionResenaGradiente(
    calificacion: String,
    modifier: Modifier = Modifier,
    style: TextStyle = MaterialTheme.typography.displayLarge,
    grosorBorde: Dp = 2.dp,
    offsetSombra: Dp = 4.dp,
    blurSombra: Dp = 4.dp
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

    val grosorBordePx = with(density) { grosorBorde.toPx() }
    val offsetSombraPx = with(density) { offsetSombra.toPx() }
    val blurSombraPx = with(density) { blurSombra.toPx() }

    val estiloBase = style.copy(
        fontFamily = AppSecondaryFontFamily
    )

    Box(
        modifier = modifier
            .padding(horizontal = grosorBorde * 2, vertical = offsetSombra)
    ) {

        Text(
            text = calificacion,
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
            text = calificacion,
            style = estiloBase.copy(
                brush = gradienteBorde,
                drawStyle = Stroke(
                    width = grosorBordePx
                )
            )
        )

        Text(
            text = calificacion,
            style = estiloBase.copy(
                brush = gradienteRelleno
            )
        )
    }
}