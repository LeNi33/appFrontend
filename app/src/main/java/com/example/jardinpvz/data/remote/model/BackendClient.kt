package com.example.jardinpvz.data.remote.model


import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object BackendClient {
    // 10.0.2.2 es el "localhost" desde el punto de vista del emulador Android
    // Aquí especificamos el puerto 8081 que configuraste en Spring Boot
    private const val BASE_URL = "http://10.0.2.2:9090/api/"

    val api: JardinApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(JardinApi::class.java)
    }
}
