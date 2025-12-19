package com.example.jardinpvz.ui.roles

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import com.example.jardinpvz.R

class RolesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_roles)

        // Botón simple para volver, buscado por ID clásico para no complicar con binding aquí
        findViewById<View>(R.id.btnVolver).setOnClickListener {
            finish()
        }
    }
}