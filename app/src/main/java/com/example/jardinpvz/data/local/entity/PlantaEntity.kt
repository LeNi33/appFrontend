package com.example.jardinpvz.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "tabla_plantas")
data class PlantaEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nombre: String,
    val apodo: String,
    val tipo: String,
    val ubicacion: String,

    // Estadísticas
    val nivelAgua: Int,
    val nivelLuz: String,
    val esToxica: Boolean,

    // NUEVO CAMPO: Ruta de la foto
    val imagenUri: String? = null,

    val estaMuerta: Boolean = false,

    val fechaRiego: Long
    // Agrega este campo al final del constructor

) : Serializable