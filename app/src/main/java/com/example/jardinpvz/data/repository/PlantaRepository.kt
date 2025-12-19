package com.example.jardinpvz.data.repository

import com.example.jardinpvz.data.local.dao.PlantaDao
import com.example.jardinpvz.data.local.entity.PlantaEntity
import kotlinx.coroutines.flow.Flow

class PlantaRepository(private val plantaDao: PlantaDao) {

    // Aquí centralizamos la lógica.
    // Más adelante, aquí decidiremos si traemos datos de Room (Local) o de Retrofit (Backend).

    val todasLasPlantas: Flow<List<PlantaEntity>> = plantaDao.obtenerPlantasVivas()
    val cementerio: Flow<List<PlantaEntity>> = plantaDao.obtenerCementerio()

    suspend fun insertar(planta: PlantaEntity) {
        plantaDao.insertarPlanta(planta)
    }

    suspend fun actualizar(planta: PlantaEntity) {
        plantaDao.actualizarPlanta(planta)
    }

    suspend fun eliminar(planta: PlantaEntity) {
        plantaDao.eliminarPlanta(planta)
    }
}