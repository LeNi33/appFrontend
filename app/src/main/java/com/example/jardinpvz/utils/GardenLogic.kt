package com.example.jardinpvz.utils


object GardenLogic {

    /**
     * Regla 1: Si tiene menos de 30% de agua, necesita riego urgente.
     */
    fun necesitaAgua(nivelAguaActual: Int): Boolean {
        return nivelAguaActual < 30
    }

    /**
     * Regla 2: Plantas tóxicas dan doble experiencia (20xp), normales dan 10xp.
     */
    fun calcularExperiencia(esToxica: Boolean): Int {
        return if (esToxica) 20 else 10
    }

    /**
     * Regla 3: Solo es segura para mascotas si NO es tóxica.
     */
    fun esSeguraParaMascotas(esToxica: Boolean): Boolean {
        return !esToxica
    }
}