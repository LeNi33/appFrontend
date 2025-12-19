package com.example.jardinpvz

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.jardinpvz.databinding.ActivityMainBinding
import com.example.jardinpvz.ui.dashboard.AddPlantActivity
import com.example.jardinpvz.ui.dashboard.PlantDetailActivity
import com.example.jardinpvz.ui.dashboard.PlantaAdapter
import com.example.jardinpvz.ui.drplanta.DrPlantaActivity
import com.example.jardinpvz.ui.roles.RolesActivity
import com.example.jardinpvz.ui.viewmodel.PlantaViewModel
import com.example.jardinpvz.ui.viewmodel.PlantaViewModelFactory
import com.example.jardinpvz.utils.SessionManager
import com.example.jardinpvz.data.remote.RetrofitClient
import com.example.jardinpvz.data.remote.model.WeatherResponse
import com.example.jardinpvz.ui.profile.ProfileActivity
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var plantaViewModel: PlantaViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        setupViewModel()
    }

    private fun setupUI() {
        // 1. Mostrar Rol Actual
        val rolActual = SessionManager.obtenerRol(this)
        Toast.makeText(this, "Identificado como: ${rolActual.uppercase()}", Toast.LENGTH_SHORT).show()

        // 2. Botón de Roles (?)
        binding.btnRoles.setOnClickListener {
            startActivity(Intent(this, RolesActivity::class.java))
        }

        // Botón Perfil
        binding.btnPerfil.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        // 3. Botón Dr Planta (Crazy Dave) - SIEMPRE VISIBLE
        binding.btnDrPlanta.visibility = View.VISIBLE

        binding.btnDrPlanta.setOnClickListener {
            // Lógica: Solo VIPs entran, los demás reciben mensaje de suscripción
            if (rolActual == SessionManager.ROL_BOTANICO || rolActual == SessionManager.ROL_CRAZY_DAVE) {
                startActivity(Intent(this, DrPlantaActivity::class.java))
            } else {
                Toast.makeText(this, "¡Solo VIPs! Suscríbete para consejos de Dave 🧠", Toast.LENGTH_LONG).show()
            }
        }

        // 4. Clima: Solo se carga si eres VIP
        if (rolActual == SessionManager.ROL_BOTANICO || rolActual == SessionManager.ROL_CRAZY_DAVE) {
            obtenerClima()
        } else {
            binding.tvTitle.text = "Jardín (Modo Básico)"
        }

        // 5. Configurar RecyclerView y Botón Agregar
        val adapter = PlantaAdapter { plantaClick ->
            val intent = Intent(this, PlantDetailActivity::class.java)
            intent.putExtra("PLANTA", plantaClick)
            startActivity(intent)
        }
        binding.rvPlantas.layoutManager = LinearLayoutManager(this)
        binding.rvPlantas.adapter = adapter

        binding.fabAdd.setOnClickListener {
            startActivity(Intent(this, AddPlantActivity::class.java))
        }
    }

    private fun setupViewModel() {
        val app = application as JardinPvZApp
        val factory = PlantaViewModelFactory(app.repository)
        plantaViewModel = ViewModelProvider(this, factory)[PlantaViewModel::class.java]

        plantaViewModel.todasLasPlantas.observe(this) { plantas ->
            val adapter = binding.rvPlantas.adapter as PlantaAdapter
            if (plantas.isEmpty()) {
                binding.tvEmpty.visibility = View.VISIBLE
                binding.rvPlantas.visibility = View.GONE
            } else {
                binding.tvEmpty.visibility = View.GONE
                binding.rvPlantas.visibility = View.VISIBLE
                adapter.submitList(plantas)
            }
        }
    }

    private fun obtenerClima() {
        RetrofitClient.instance.getWeather(-33.44, -70.66).enqueue(object : Callback<WeatherResponse> {
            override fun onResponse(call: Call<WeatherResponse>, response: Response<WeatherResponse>) {
                if (response.isSuccessful) {
                    val clima = response.body()?.currentWeather
                    clima?.let {
                        val estado = when {
                            it.weatherCode == 0 -> "☀️ Soleado"
                            it.weatherCode in 1..3 -> "⛅ Nublado"
                            it.weatherCode >= 51 -> "🌧️ Lluvia"
                            else -> "🌡️ Normal"
                        }
                        binding.tvTitle.text = "Jardín Zen | ${it.temperature}°C $estado"
                    }
                }
            }
            override fun onFailure(call: Call<WeatherResponse>, t: Throwable) {
                binding.tvTitle.text = "Jardín Zen (Offline)"
            }
        })
    }
}