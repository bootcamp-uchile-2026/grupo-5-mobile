package cl.bootcamp.leeconnos.data.api.dto

import com.google.gson.annotations.SerializedName

data class CategoriaDto(
    @SerializedName("nombre")
    val nombre: String,
    @SerializedName("cantidad")
    val cantidad: Int
)
