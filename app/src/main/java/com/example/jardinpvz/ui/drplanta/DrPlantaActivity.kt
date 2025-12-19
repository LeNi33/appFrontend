package com.example.jardinpvz.ui.drplanta

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.jardinpvz.databinding.ActivityDrPlantaBinding
import kotlin.random.Random

class DrPlantaActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDrPlantaBinding

    private val consejosDave = listOf(
        "¡Los Zombis odian el agua! Pero tus plantas la aman.",
        "Wabby Wabbo: Si las hojas están amarillas, ¡es falta de nitrógeno!",
        "Pon música clásica, a los Girasoles les encanta Mozart.",
        "¡Cuidado! Si ves bichos blancos, usa jabón potásico... ¡O UNA NUEZ!",
        "Raaaaaa... (No las riegues a pleno sol o se quemarán)",
        "¿Por qué puse una nuez en mi mano? ¡Porque estoy loco!",
        "Los tacos son la fuente de poder suprema."
    )

    private val noticiasZombis = listOf(
        "🧟 URGENTE: Zombis prometen volverse vegetarianos si les das tofu.",
        "🧠 SALUD: El Dr. Zomboss recomienda comer 5 cerebros al día.",
        "🚧 TRÁFICO: Horda de conos bloquea el Jardín Frontal.",
        "🏈 DEPORTES: Zombie All-Star se lesiona al tropezar con una papa.",
        "🏠 VIVIENDA: Se alquila piscina en el patio trasero. Incluye niebla."
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDrPlantaBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Cargar datos iniciales
        cargarConsejo()
        cargarNoticias()

        // Botón Consejo
        binding.btnPedirConsejo.setOnClickListener {
            cargarConsejo()
        }

        // Botón Tienda (Extra rápido)
        binding.btnTienda.setOnClickListener {
            Toast.makeText(this, "🛒 ¡CERRADO! Dave fue a buscar tacos.", Toast.LENGTH_SHORT).show()
        }

        // Botón Sonido (Extra fácil)
        binding.btnSonido.setOnClickListener {
            Toast.makeText(this, "🔊 WABBY WABBO RA RA RAAAA!", Toast.LENGTH_LONG).show()
        }
    }

    private fun cargarConsejo() {
        val consejoRandom = consejosDave[Random.nextInt(consejosDave.size)]
        binding.tvConsejo.text = consejoRandom
    }

    private fun cargarNoticias() {
        // Seleccionamos 3 noticias aleatorias para mostrar
        val noticiasMezcladas = noticiasZombis.shuffled().take(3)
        val textoNoticias = StringBuilder()

        noticiasMezcladas.forEach { noticia ->
            textoNoticias.append("• $noticia\n\n")
        }

        binding.tvNoticias.text = textoNoticias.toString()
    }
}