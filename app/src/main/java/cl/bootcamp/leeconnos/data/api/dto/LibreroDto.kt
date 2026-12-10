package cl.bootcamp.leeconnos.data.api.dto

import com.google.gson.annotations.SerializedName

data class LibreroDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("slug")
    val slug: String,
    @SerializedName("nombre")
    val nombre: String,
    @SerializedName("nombreCorto")
    val nombreCorto: String,
    @SerializedName("etiquetas")
    val etiquetas: List<String>?,
    @SerializedName("cita")
    val cita: String?,
    @SerializedName("fotoUrl")
    val fotoUrl: String?,
    @SerializedName("seguidores")
    val seguidores: Int
)
