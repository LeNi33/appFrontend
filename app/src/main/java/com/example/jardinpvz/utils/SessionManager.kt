package com.example.jardinpvz.utils

import android.content.Context
import android.content.SharedPreferences

object SessionManager {
    private const val PREF_NAME = "JardinPvzSession"
    private const val KEY_ROLE = "user_role"

    // Definimos los 4 roles de la rúbrica
    const val ROL_NOVATO = "novato"     // Solo local
    const val ROL_JARDINERO = "jardinero" // Local + Riego
    const val ROL_BOTANICO = "botanico"   // Premium: Clima + Dr. Planta
    const val ROL_CRAZY_DAVE = "admin"    // Dios: Todo + Borrar BD

    fun guardarRol(context: Context, rol: String) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_ROLE, rol).apply()
    }

    fun obtenerRol(context: Context): String {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return prefs.getString(KEY_ROLE, ROL_NOVATO) ?: ROL_NOVATO
    }

    fun cerrarSesion(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        prefs.edit().clear().apply()
    }
}