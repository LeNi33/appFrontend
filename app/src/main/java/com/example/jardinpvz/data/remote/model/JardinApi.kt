package com.example.jardinpvz.data.remote.model


import com.example.jardinpvz.data.local.entity.PlantaEntity
import com.example.jardinpvz.data.local.entity.UserEntity
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface JardinApi {
    // --- PLANTAS ---

    // Obtener todas las plantas del servidor
    @GET("plantas")
    fun obtenerPlantas(): Call<List<PlantaEntity>>

    // Guardar una planta (Sincronizar)
    @POST("plantas")
    fun guardarPlanta(@Body planta: PlantaEntity): Call<PlantaEntity>

    // Borrar una planta
    @DELETE("plantas/{id}")
    fun eliminarPlanta(@Path("id") id: Int): Call<Void>

    // --- USUARIOS (Auth) ---

    @POST("auth/login")
    fun login(@Body usuario: UserEntity): Call<UserEntity>

    @POST("auth/register")
    fun registrar(@Body usuario: UserEntity): Call<UserEntity>
}