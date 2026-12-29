package cl.bootcamp.leeconnos.data.local.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface LibroDao {

    // --- DESEADOS ---
    @Query("SELECT * FROM libros_locales WHERE enDeseados = 1")
    fun obtenerDeseados(): Flow<List<LibroEntity>>

    @Query("UPDATE libros_locales SET enDeseados = :enDeseados WHERE id = :libroId")
    suspend fun actualizarEstadoDeseado(libroId: String, enDeseados: Boolean)

    @Query("UPDATE libros_locales SET enDeseados = 0")
    suspend fun vaciarDeseados()

    // --- CARRITO ---
    @Query("SELECT * FROM libros_locales WHERE enCarrito = 1")
    fun obtenerCarrito(): Flow<List<LibroEntity>>

    @Query("UPDATE libros_locales SET enCarrito = :enCarrito, cantidadCarrito = :cantidad WHERE id = :libroId")
    suspend fun actualizarEstadoCarrito(libroId: String, enCarrito: Boolean, cantidad: Int = 1)

    @Query("UPDATE libros_locales SET cantidadCarrito = :cantidad WHERE id = :libroId")
    suspend fun actualizarCantidadCarrito(libroId: String, cantidad: Int)

    @Query("UPDATE libros_locales SET enCarrito = 0, cantidadCarrito = 0")
    suspend fun vaciarCarrito()

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarOActualizar(libro: LibroEntity)

    @Query("SELECT * FROM libros_locales WHERE id = :libroId LIMIT 1")
    suspend fun obtenerPorId(libroId: String): LibroEntity?

    @Query("DELETE FROM libros_locales WHERE enDeseados = 0 AND enCarrito = 0")
    suspend fun limpiarHuerfanos() // Borra registros que ya no están ni en deseados ni en carrito


    //Necesaria para problemas visuales en la cantidad del carrito que se muestra en el badge
    @Transaction
    suspend fun sincronizarCarritoCompleto(librosNuevos: List<LibroEntity>) {

        vaciarCarrito()

        librosNuevos.forEach { libro ->
            insertarOActualizar(libro)
        }

        limpiarHuerfanos()
    }

    @Transaction
    suspend fun sincronizarDeseadosCompleto(librosNuevos: List<LibroEntity>) {

        vaciarDeseados()

        librosNuevos.forEach { libro ->
            insertarOActualizar(libro)
        }

        limpiarHuerfanos()
    }
}