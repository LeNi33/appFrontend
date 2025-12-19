package com.example.jardinpvz

import com.example.jardinpvz.utils.GardenLogic
import org.junit.Test
import org.junit.Assert.*

/**
 * Pruebas Unitarias Locales (JUnit)
 */
class GardenLogicTest {

    @Test
    fun `necesitaAgua devuelve TRUE si el nivel es bajo`() {

        val resultado = GardenLogic.necesitaAgua(10)
        assertTrue("La planta debería pedir agua con 10%", resultado)
    }

    @Test
    fun `necesitaAgua devuelve FALSE si esta hidratada`() {

        val resultado = GardenLogic.necesitaAgua(80)
        assertFalse("La planta no debería pedir agua con 80%", resultado)
    }

    @Test
    fun `calcularExperiencia da el doble para plantas toxicas`() {

        val xpToxica = GardenLogic.calcularExperiencia(esToxica = true)
        assertEquals(20, xpToxica)


        val xpNormal = GardenLogic.calcularExperiencia(esToxica = false)
        assertEquals(10, xpNormal)
    }

    @Test
    fun `esSeguraParaMascotas funciona correctamente`() {

        assertFalse(GardenLogic.esSeguraParaMascotas(true))


        assertTrue(GardenLogic.esSeguraParaMascotas(false))
    }
}