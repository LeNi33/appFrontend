package com.example.jardinpvz.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

// @Entity le dice a Android que esto es una tabla en la base de datos LOCAL
@Entity(tableName = "plantas_table")
data class Planta(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,           // Ej: "Poto Bajo"
    val apodo: String,            // Ej: "Lanza-potus"
    val tipo: String,             // Ej: "Interior"
    val nivelAgua: Int,           // 0 a 100
    val nivelLuzRequerido: String,// "Sombra", "Sol"
    val fechaRiego: Long,         // Timestamp
    val imagenUrl: String,        // Foto
    val esToxica: Boolean,        // true/false

    // Estado "Zombi" o Salud
    val salud: Int = 100,         // Si llega a 0 -> Cementerio
    val estaMuerta: Boolean = false
) : Serializable