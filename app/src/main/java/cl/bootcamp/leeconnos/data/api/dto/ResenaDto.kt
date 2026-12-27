package cl.bootcamp.leeconnos.data.api.dto

import com.google.gson.annotations.SerializedName

data class ResenasPaginadasDto(
    @SerializedName("items")
    val items: List<ResenaDto>,
    @SerializedName("total")
    val total: Int,
    @SerializedName("page")
    val page: Int,
    @SerializedName("limit")
    val limit: Int,
    @SerializedName("totalPages")
    val totalPages: Int,
    @SerializedName("resumen")
    val resumen: ResumenResenasDto?
)

data class ResenaDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("libroId")
    val libroId: String,
    @SerializedName("usuarioId")
    val usuarioId: String,
    @SerializedName("autor")
    val autor: AutorResenaDto,
    @SerializedName("tipo")
    val tipo: String,
    @SerializedName("calificacion")
    val calificacion: Int,
    @SerializedName("titulo")
    val titulo: String?,
    @SerializedName("comentario")
    val comentario: String?,
    @SerializedName("verificada")
    val verificada: Boolean,
    @SerializedName("fecha")
    val fecha: String
)

data class AutorResenaDto(
    @SerializedName("id")
    val id: String,
    @SerializedName("nombre")
    val nombre: String,
    @SerializedName("avatarUrl")
    val avatarUrl: String?,
    @SerializedName("rol")
    val rol: String
)

data class ResumenResenasDto(
    @SerializedName("promedio")
    val promedio: Double,
    @SerializedName("cantidad")
    val cantidad: Int,
    @SerializedName("distribucion")
    val distribucion: Map<String, Int>
)
