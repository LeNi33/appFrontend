package com.example.jardinpvz.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.jardinpvz.data.local.entity.UserEntity

@Dao
interface UserDao {
    @Insert
    suspend fun registrarUsuario(usuario: UserEntity)

    @Query("SELECT * FROM usuarios WHERE email = :email AND password = :password LIMIT 1")
    suspend fun login(email: String, password: String): UserEntity?

    @Query("SELECT * FROM usuarios WHERE email = :email LIMIT 1")
    suspend fun buscarPorEmail(email: String): UserEntity?
}