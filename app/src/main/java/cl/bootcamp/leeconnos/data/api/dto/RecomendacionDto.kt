package cl.bootcamp.leeconnos.data.api.dto

import com.google.gson.annotations.SerializedName

data class RecomendacionDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("libro")
    val libro: LibroDto,
    @SerializedName("nota")
    val nota: String?,
    @SerializedName("notaPersonal")
    val notaPersonal: String?,
    @SerializedName("destacada")
    val destacada: Boolean,
    @SerializedName("orden")
    val orden: Int,
    @SerializedName("fecha")
    val fecha: String,
    @SerializedName("librero")
    val librero: LibreroDto
)
