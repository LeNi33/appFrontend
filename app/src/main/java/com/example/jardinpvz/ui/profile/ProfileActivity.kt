package com.example.jardinpvz.ui.profile

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.jardinpvz.databinding.ActivityProfileBinding
import com.example.jardinpvz.ui.auth.LoginActivity
import com.example.jardinpvz.utils.SessionManager

class ProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val rol = SessionManager.obtenerRol(this)

        // Cargar datos actuales (Simulado por ahora)
        binding.etNombrePerfil.setText("Jardinero PvZ")
        binding.tvRolPerfil.text = "Rango actual: ${rol.uppercase()}"

        // Lógica de Modificación de Perfil
        binding.btnGuardarPerfil.setOnClickListener {
            val nuevoNombre = binding.etNombrePerfil.text.toString()
            if (nuevoNombre.isNotEmpty()) {
                // "MODIFICACIÓN DE PERFIL"
                Toast.makeText(this, "Perfil actualizado a: $nuevoNombre", Toast.LENGTH_SHORT).show()

            } else {
                Toast.makeText(this, "El nombre no puede estar vacío", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnCerrarSesion.setOnClickListener {
            getSharedPreferences("JardinPvzSession", MODE_PRIVATE).edit().clear().apply()
            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        binding.btnVolver.setOnClickListener { finish() }
    }
}