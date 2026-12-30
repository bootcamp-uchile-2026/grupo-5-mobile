package cl.bootcamp.leeconnos.utils

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class TamanoValoracion(
    val anchoPlanta: Dp,
    val altoPlanta: Dp,
    val grosorBorde: Dp,
    val sombra: Dp,
    val obtenerEstilo: (Typography) -> TextStyle
) {
    GRANDE(
        anchoPlanta = 59.dp,
        altoPlanta = 97.dp,
        grosorBorde = 2.dp,
        sombra = 4.dp,
        obtenerEstilo = { it.displayLarge }
    ),
    PEQUENO(
        anchoPlanta = 32.dp,
        altoPlanta = 52.dp,
        grosorBorde = 1.dp,
        sombra = 2.dp,
        obtenerEstilo = { it.headlineLarge }
    )
}