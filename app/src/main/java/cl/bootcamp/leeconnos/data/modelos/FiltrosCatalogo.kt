package cl.bootcamp.leeconnos.data.modelos

data class FiltrosCatalogo(
    val categoria: String? = null,
    val query: String? = null,
    val subgeneros: List<String> = emptyList(),
    val editoriales: List<String> = emptyList(),
    val autores: List<String> = emptyList(),
    val etiquetas: List<String> = emptyList(),
    val precioMin: Int? = null,
    val precioMax: Int? = null,
    val enOferta: Boolean? = null,
    val enStock: Boolean? = null,
    val formato: String? = null,
    val orden: String = "novedades",
    val page: Int = 1,
    val limit: Int = 12
)
