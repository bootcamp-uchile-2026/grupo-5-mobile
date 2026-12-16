package cl.bootcamp.leeconnos.utils

import java.text.NumberFormat
import java.util.Locale

fun Int.formatoPesos(): String {

    val localeChile = Locale.forLanguageTag("es-CL")
    val formato = NumberFormat.getCurrencyInstance(localeChile).apply {
        maximumFractionDigits = 0
    }
    return formato.format(this)
}