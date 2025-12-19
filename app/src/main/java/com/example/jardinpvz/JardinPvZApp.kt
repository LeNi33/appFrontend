package com.example.jardinpvz


import android.app.Application
import com.example.jardinpvz.data.local.AppDatabase
import com.example.jardinpvz.data.repository.PlantaRepository

class JardinPvZApp : Application() {
    // Lazy: Solo se crea cuando se necesita por primera vez
    val database by lazy { AppDatabase.getDatabase(this) }
    val repository by lazy { PlantaRepository(database.plantaDao()) }
}