package cl.bootcamp.leeconnos.data.local.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import cl.bootcamp.leeconnos.data.api.dto.CategoriaDto
import com.google.common.reflect.TypeToken
import com.google.gson.Gson

@Entity(tableName = "generos")
data class GeneroEntity(
    @PrimaryKey
    val nombre: String,
    val tipo: String,
    val categoriasJson: String // guardo como json porque la respuesta del endpoint es compleja
) {

    //Transforma el json en una lista de categorias
    fun obtenerCategorias(): List<CategoriaDto> {
        if (categoriasJson.isBlank()) return emptyList()
        val type = object : TypeToken<List<CategoriaDto>>() {}.type
        return Gson().fromJson(categoriasJson, type)
    }
}
