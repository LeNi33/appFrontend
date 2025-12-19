package com.example.jardinpvz.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.jardinpvz.data.local.dao.PlantaDao
import com.example.jardinpvz.data.local.dao.UserDao
import com.example.jardinpvz.data.local.dao.BitacoraDao
import com.example.jardinpvz.data.local.entity.PlantaEntity
import com.example.jardinpvz.data.local.entity.UserEntity
import com.example.jardinpvz.data.local.entity.BitacoraEntity

// VERSION 4: Agregamos Bitacora y campo imagen en Planta
@Database(
    entities = [PlantaEntity::class, UserEntity::class, BitacoraEntity::class],
    version = 4,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun plantaDao(): PlantaDao
    abstract fun userDao(): UserDao
    abstract fun bitacoraDao(): BitacoraDao // <-- Nuevo DAO

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "jardin_pvz_database"
                )
                    .fallbackToDestructiveMigration() // Borra y crea de nuevo si cambia la versión
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}