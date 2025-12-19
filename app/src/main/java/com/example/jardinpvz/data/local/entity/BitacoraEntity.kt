package com.example.jardinpvz.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bitacora")
data class BitacoraEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val plantaId: Int, // ID de la planta que cuidaste
    val accion: String, // Ej: "Riego", "Fertilizante"
    val fecha: Long = System.currentTimeMillis()
)
