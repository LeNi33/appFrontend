package com.example.jardinpvz.ui.auth

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.jardinpvz.JardinPvZApp
import com.example.jardinpvz.MainActivity
import com.example.jardinpvz.databinding.ActivityLoginBinding
import com.example.jardinpvz.utils.SessionManager
import kotlinx.coroutines.launch

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
    }

    private fun setupListeners() {
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                val db = (application as JardinPvZApp).database

                // Lanzamos corrutina para consultar BD
                lifecycleScope.launch {
                    val usuarioEncontrado = db.userDao().login(email, password)

                    if (usuarioEncontrado != null) {
                        // ¡LOGIN CORRECTO!

                        // 1. Guardar sesión
                        SessionManager.guardarRol(this@LoginActivity, usuarioEncontrado.rol)

                        Toast.makeText(this@LoginActivity, "Bienvenido ${usuarioEncontrado.nombre}", Toast.LENGTH_SHORT).show()

                        // 2. Ir al Home (MainActivity)
                        val intent = Intent(this@LoginActivity, MainActivity::class.java)
                        startActivity(intent)
                        finish()
                    } else {
                        // FIX: Usamos LENGTH_LONG en vez de LENGTH_ERROR
                        Toast.makeText(this@LoginActivity, "Correo o contraseña incorrectos", Toast.LENGTH_LONG).show()
                    }
                }
            } else {
                Toast.makeText(this, "Completa los campos", Toast.LENGTH_SHORT).show()
            }
        }

        binding.tvForgotPassword.setOnClickListener {
            Toast.makeText(this, "Función recuperar contraseña", Toast.LENGTH_SHORT).show()
        }

        // Ahora este ID sí existe en el XML corregido
        binding.tvIrARegistro.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}