package cl.bootcamp.leeconnos.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface GeneroDao {

    @Query("SELECT * FROM generos")
    fun obtenerGeneros(): Flow<List<GeneroEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarGeneros(generos: List<GeneroEntity>)

    @Query("DELETE FROM generos")
    suspend fun borrarTodos()

    @Transaction
    suspend fun sincronizarGeneros(generosNuevos: List<GeneroEntity>) {
        borrarTodos()
        insertarGeneros(generosNuevos)
    }
}