package cl.bootcamp.leeconnos.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        LibroEntity::class,
        DireccionEntity::class,
        GeneroEntity::class
    ], version = 4, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun libroDao(): LibroDao
    abstract fun direccionDao(): DireccionDao

    abstract fun generoDao(): GeneroDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "leeconnos_database"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true) //Para pruebas
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}