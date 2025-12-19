package com.example.jardinpvz.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "usuarios")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nombre: String,
    val email: String,
    val password: String, // En app real se encripta, aquí texto plano por simplicidad académica
    val rol: String // "novato", "botanico", "admin"
)