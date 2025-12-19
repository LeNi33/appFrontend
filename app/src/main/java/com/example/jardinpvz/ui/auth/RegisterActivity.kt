package com.example.jardinpvz.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.jardinpvz.JardinPvZApp
import com.example.jardinpvz.data.local.entity.UserEntity
import com.example.jardinpvz.databinding.ActivityRegisterBinding
import kotlinx.coroutines.launch

class RegisterActivity : AppCompatActivity() {
    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Configurar Spinner de Roles
        val roles = listOf("Novato", "Jardinero", "Botanico (VIP)")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, roles)
        binding.spRol.adapter = adapter

        // Botón Registrar
        binding.btnRegistrar.setOnClickListener {
            registrarUsuario()
        }

        // Link a Login
        binding.tvIrALogin.setOnClickListener {
            finish() // Vuelve atrás (al Login)
        }
    }

    private fun registrarUsuario() {
        val nombre = binding.etRegNombre.text.toString()
        val email = binding.etRegEmail.text.toString()
        val pass = binding.etRegPass.text.toString()
        val rolSeleccionado = binding.spRol.selectedItem.toString()

        // Mapear el rol visual al rol interno
        val rolCodigo = when {
            rolSeleccionado.contains("Botanico") -> "botanico"
            else -> "novato"
        }

        if (nombre.isNotEmpty() && email.isNotEmpty() && pass.isNotEmpty()) {
            val db = (application as JardinPvZApp).database

            lifecycleScope.launch {
                // Verificar si ya existe
                val existe = db.userDao().buscarPorEmail(email)
                if (existe == null) {
                    // Crear nuevo
                    val nuevoUsuario = UserEntity(nombre = nombre, email = email, password = pass, rol = rolCodigo)
                    db.userDao().registrarUsuario(nuevoUsuario)

                    Toast.makeText(this@RegisterActivity, "¡Registro Exitoso!", Toast.LENGTH_SHORT).show()
                    finish() // Volver al login para que entre
                } else {
                    // FIX: Usamos LENGTH_LONG en vez de LENGTH_ERROR
                    Toast.makeText(this@RegisterActivity, "Ese correo ya está registrado", Toast.LENGTH_LONG).show()
                }
            }
        } else {
            Toast.makeText(this, "Llena todos los campos", Toast.LENGTH_SHORT).show()
        }
    }
}