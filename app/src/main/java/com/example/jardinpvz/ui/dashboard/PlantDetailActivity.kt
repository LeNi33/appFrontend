package com.example.jardinpvz.ui.dashboard

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.example.jardinpvz.JardinPvZApp
import com.example.jardinpvz.R
import com.example.jardinpvz.data.local.entity.BitacoraEntity
import com.example.jardinpvz.data.local.entity.PlantaEntity
import com.example.jardinpvz.databinding.ActivityPlantDetailBinding
import com.example.jardinpvz.ui.viewmodel.PlantaViewModel
import com.example.jardinpvz.ui.viewmodel.PlantaViewModelFactory
import kotlinx.coroutines.launch

class PlantDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPlantDetailBinding
    private lateinit var plantaViewModel: PlantaViewModel
    private lateinit var plantaActual: PlantaEntity

    // ID del canal de notificaciones
    private val CHANNEL_ID = "jardin_pvz_channel"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPlantDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializar ViewModel
        val app = application as JardinPvZApp
        val factory = PlantaViewModelFactory(app.repository)
        plantaViewModel = ViewModelProvider(this, factory)[PlantaViewModel::class.java]

        // Recibir planta
        @Suppress("DEPRECATION")
        plantaActual = intent.getSerializableExtra("PLANTA") as PlantaEntity

        createNotificationChannel() // Crear canal para notificaciones
        setupUI()
        setupListeners()
    }

    private fun setupUI() {
        binding.tvDetalleNombre.text = plantaActual.nombre
        binding.tvDetalleTipo.text = "Alias: ${plantaActual.apodo}\nUbicación: ${plantaActual.ubicacion}"
        actualizarBarraAgua()

        // Cargar FOTO si existe
        if (plantaActual.imagenUri != null) {
            try {
                binding.ivDetalleFoto.setImageURI(Uri.parse(plantaActual.imagenUri))
            } catch (e: Exception) {
                // Si falla (ej: borraste la foto de la galería), ponemos la default
                binding.ivDetalleFoto.setImageResource(R.drawable.ic_launcher_foreground)
            }
        }
    }

    private fun actualizarBarraAgua() {
        binding.pbAgua.progress = plantaActual.nivelAgua
        binding.tvNivelAgua.text = "Hidratación: ${plantaActual.nivelAgua}%"
    }

    private fun setupListeners() {
        // ACCIÓN REGAR (Update + Bitacora + Notificación)
        binding.btnRegar.setOnClickListener {
            if (plantaActual.nivelAgua < 100) {
                // 1. Actualizar planta
                plantaActual = plantaActual.copy(nivelAgua = 100)
                plantaViewModel.insertar(plantaActual)

                // 2. Registrar en Bitacora
                registrarEnBitacora("Riego Completo")

                // 3. Notificación (Recurso Nativo)
                lanzarNotificacion()

                actualizarBarraAgua()
                Toast.makeText(this, "¡Glu glu! Planta regada 💧", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "¡Ya no tiene sed!", Toast.LENGTH_SHORT).show()
            }
        }

        // ACCIÓN BORRAR (Delete)
        binding.btnEliminar.setOnClickListener {
            plantaViewModel.eliminarPlanta(plantaActual)
            Toast.makeText(this, "Planta vendida a Crazy Dave", Toast.LENGTH_SHORT).show()
            finish()
        }
    }

    private fun registrarEnBitacora(accion: String) {
        // Accedemos a la DB directamente para guardar la bitácora rápidamente
        // (Idealmente esto iría en el ViewModel, pero para simplificar lo hacemos aquí)
        val app = application as JardinPvZApp
        lifecycleScope.launch {
            val registro = BitacoraEntity(plantaId = plantaActual.id, accion = accion)
            app.database.bitacoraDao().registrarEvento(registro)
        }
    }

    private fun createNotificationChannel() {
        // Las notificaciones requieren un canal en Android 8.0+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val name = "Notificaciones Jardín"
            val descriptionText = "Avisos de riego y cuidados"
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                description = descriptionText
            }
            val notificationManager: NotificationManager =
                getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }

    private fun lanzarNotificacion() {
        // Comprobar permiso para Android 13+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                // Pedir permiso si no lo tenemos (Simplificado: pide y sale)
                ActivityCompat.requestPermissions(this, arrayOf(Manifest.permission.POST_NOTIFICATIONS), 1)
                return
            }
        }

        val builder = NotificationCompat.Builder(this, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.ic_dialog_info) // Usa un icono válido de tu proyecto
            .setContentTitle("¡Planta Cuidada!")
            .setContentText("Has regado a ${plantaActual.nombre}. ¡Buen trabajo!")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)

        with(NotificationManagerCompat.from(this)) {
            notify(1001, builder.build())
        }
    }
}