package cl.bootcamp.leeconnos.data.api.dto

import com.google.gson.annotations.SerializedName

data class FiltrosDto(
    @SerializedName("editoriales")
    val editoriales: List<OpcionFiltroDto> = emptyList(),
    @SerializedName("subgeneros")
    val subgeneros: List<OpcionFiltroDto> = emptyList(),
    @SerializedName("autores")
    val autores: List<OpcionFiltroDto> = emptyList(),
    @SerializedName("etiquetas")
    val etiquetas: List<OpcionFiltroDto> = emptyList(),
    @SerializedName("precioMin")
    val precioMin: Int = 0,
    @SerializedName("precioMax")
    val precioMax: Int = 0,
    @SerializedName("enOferta")
    val enOferta: Int = 0
)

data class OpcionFiltroDto(
    @SerializedName("valor")
    val valor: String,
    @SerializedName("cantidad")
    val cantidad: Int
)

