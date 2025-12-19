package com.example.jardinpvz.data.local.dao

import androidx.room.*
import com.example.jardinpvz.data.local.entity.PlantaEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PlantaDao {

    // 1. Insertar (Create)
    // OnConflictStrategy.REPLACE: Si ya existe, la sobrescribe.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarPlanta(planta: PlantaEntity)

    // 2. Leer Todas (Read) - Devuelve un Flow (datos en tiempo real)
    @Query("SELECT * FROM tabla_plantas WHERE estaMuerta = 0 ORDER BY id DESC")
    fun obtenerPlantasVivas(): Flow<List<PlantaEntity>>

    // 3. Leer Muertas (Para el Cementerio)
    @Query("SELECT * FROM tabla_plantas WHERE estaMuerta = 1 ORDER BY id DESC")
    fun obtenerCementerio(): Flow<List<PlantaEntity>>

    // 4. Actualizar (Update) - Ej: Cuando riegas la planta
    @Update
    suspend fun actualizarPlanta(planta: PlantaEntity)

    // 5. Borrar (Delete)
    @Delete
    suspend fun eliminarPlanta(planta: PlantaEntity)

    // Buscar por nombre (Para el buscador)
    @Query("SELECT * FROM tabla_plantas WHERE nombre LIKE '%' || :busqueda || '%'")
    fun buscarPlanta(busqueda: String): Flow<List<PlantaEntity>>
}