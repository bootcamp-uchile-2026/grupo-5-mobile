package cl.bootcamp.leeconnos.data.api.dto

import com.google.gson.annotations.SerializedName

data class ListaDeseadosDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("libros")
    val librosIds: List<String>?,
    @SerializedName("items")
    val items: List<LibroDto>,
    @SerializedName("fechaCreacion")
    val fechaCreacion: String
)
