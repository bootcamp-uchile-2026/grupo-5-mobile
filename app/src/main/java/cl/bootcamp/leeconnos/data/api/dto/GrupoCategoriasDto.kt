package cl.bootcamp.leeconnos.data.api.dto

import com.google.gson.annotations.SerializedName

data class GrupoCategoriasDto(
    @SerializedName("grupo")
    val grupo: String,
    @SerializedName("tipo")
    val tipo: String,
    @SerializedName("categorias")
    val categorias: List<CategoriaDto>
)
