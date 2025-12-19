package com.example.jardinpvz.ui.viewmodel

import androidx.lifecycle.*
import com.example.jardinpvz.data.local.entity.PlantaEntity
import com.example.jardinpvz.data.repository.PlantaRepository
import kotlinx.coroutines.launch

class PlantaViewModel(private val repository: PlantaRepository) : ViewModel() {

    // Convierte el Flow de la base de datos a LiveData para la vista
    val todasLasPlantas: LiveData<List<PlantaEntity>> = repository.todasLasPlantas.asLiveData()

    // CREAR / UPDATE: Sirve tanto para crear nueva como para actualizar (ej: regar)
    fun insertar(planta: PlantaEntity) = viewModelScope.launch {
        repository.insertar(planta)
    }

    // DELETE: Borra la planta físicamente de la base de datos
    fun eliminarPlanta(planta: PlantaEntity) = viewModelScope.launch {
        repository.eliminar(planta)
    }

    // OPCIONAL: Si prefieres la lógica del "Cementerio" en vez de borrar
    fun moverAlCementerio(planta: PlantaEntity) = viewModelScope.launch {
        val plantaMuerta = planta.copy(estaMuerta = true)
        repository.actualizar(plantaMuerta)
    }
}

// FACTORY: Necesario para pasar el repositorio al ViewModel
class PlantaViewModelFactory(private val repository: PlantaRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(PlantaViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return PlantaViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}