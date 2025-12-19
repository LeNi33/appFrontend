package com.example.jardinpvz.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.jardinpvz.data.local.entity.BitacoraEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BitacoraDao {
    @Insert
    suspend fun registrarEvento(bitacora: BitacoraEntity)

    @Query("SELECT * FROM bitacora WHERE plantaId = :plantaId ORDER BY fecha DESC")
    fun obtenerHistorialPorPlanta(plantaId: Int): Flow<List<BitacoraEntity>>
}