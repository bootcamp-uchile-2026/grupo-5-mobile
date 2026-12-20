package cl.bootcamp.leeconnos.utils

import cl.bootcamp.leeconnos.R

fun obtenerImagerParaGenero(nombre: String): Int {
    return when (nombre.lowercase()) {
        "ficción" -> R.drawable.genero_ficcion
        "no ficción" -> R.drawable.genero_no_ficcion
        "arte y diseño" -> R.drawable.genero_arte_y_diseno
        "bienestar" -> R.drawable.genero_bienestar
        "negocios" -> R.drawable.genero_negocios
        else -> R.drawable.genero_ficcion
    }
}