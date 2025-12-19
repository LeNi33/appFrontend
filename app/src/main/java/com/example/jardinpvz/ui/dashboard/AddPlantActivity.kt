package com.example.jardinpvz.ui.dashboard

import android.Manifest
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.ViewModelProvider

import com.example.jardinpvz.JardinPvZApp
import com.example.jardinpvz.data.local.entity.PlantaEntity
import com.example.jardinpvz.data.remote.model.BackendClient// Importante para el servidor
import com.example.jardinpvz.databinding.ActivityAddPlantBinding
import com.example.jardinpvz.ui.viewmodel.PlantaViewModel
import com.example.jardinpvz.ui.viewmodel.PlantaViewModelFactory
import retrofit2.Call      // Importante
import retrofit2.Callback  // Importante
import retrofit2.Response  // Importante
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale



class AddPlantActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddPlantBinding
    private lateinit var plantaViewModel: PlantaViewModel

    private var imageUri: Uri? = null
    private var photoURI: Uri? = null

    // GALERÍA
    private val pickImageGallery = registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
        uri?.let {
            imageUri = it
            binding.ivPlantaFoto.setImageURI(it)
            binding.ivPlantaFoto.setPadding(0,0,0,0)
        }
    }

    // CÁMARA
    private val takePictureCamera = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) {
            try {
                // FIX: Decodificar Bitmap manualmente para asegurar que se muestre en todos los dispositivos
                photoURI?.let { uri ->
                    val bitmap = if (android.os.Build.VERSION.SDK_INT >= 28) {
                        val source = android.graphics.ImageDecoder.createSource(contentResolver, uri)
                        android.graphics.ImageDecoder.decodeBitmap(source)
                    } else {
                        @Suppress("DEPRECATION")
                        android.provider.MediaStore.Images.Media.getBitmap(contentResolver, uri)
                    }

                    // Asignar Bitmap decodificado y guardar URI
                    binding.ivPlantaFoto.setImageBitmap(bitmap)
                    binding.ivPlantaFoto.setPadding(0, 0, 0, 0)
                    imageUri = uri
                }
            } catch (e: Exception) {
                Toast.makeText(this, "Error al mostrar foto: ${e.message}", Toast.LENGTH_SHORT).show()
                e.printStackTrace()
            }
        } else {
            Toast.makeText(this, "Foto cancelada", Toast.LENGTH_SHORT).show()
        }
    }

    // PERMISO
    private val requestCameraPermission = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            abrirCamaraSegura()
        } else {
            Toast.makeText(this, "Se requiere permiso de cámara", Toast.LENGTH_SHORT).show()
        }
    }

    // ALMANAQUE
    private val datosAlmanaque = mapOf(
        "Poto" to PlantaInfo(esSol = false, esToxica = true, tip = "Riega cada 8 días. Resistente."),
        "Cactus" to PlantaInfo(esSol = true, esToxica = false, tip = "Casi no necesita agua. Riega 1 vez al mes."),
        "Girasol" to PlantaInfo(esSol = true, esToxica = false, tip = "Necesita sol directo. Riega seguido."),
        "Aloe" to PlantaInfo(esSol = true, esToxica = true, tip = "Savia medicinal, piel irritante."),
        "Monstera" to PlantaInfo(esSol = false, esToxica = true, tip = "Le gusta la humedad ambiental."),
        "Orquidea" to PlantaInfo(esSol = false, esToxica = false, tip = "Luz indirecta brillante.")
    )
    data class PlantaInfo(val esSol: Boolean, val esToxica: Boolean, val tip: String)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddPlantBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViewModel()
        setupSpinner()
        setupListeners()
    }

    private fun setupViewModel() {
        val app = application as JardinPvZApp
        val factory = PlantaViewModelFactory(app.repository)
        plantaViewModel = ViewModelProvider(this, factory)[PlantaViewModel::class.java]
    }

    private fun setupSpinner() {
        val ubicaciones = listOf("Jardín Zen", "Tejado", "Piscina", "Salón", "Cocina")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, ubicaciones)
        binding.spinnerUbicacion.adapter = adapter
    }

    private fun setupListeners() {
        binding.btnGaleria.setOnClickListener { pickImageGallery.launch("image/*") }

        binding.btnTomarFoto.setOnClickListener {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
                abrirCamaraSegura()
            } else {
                requestCameraPermission.launch(Manifest.permission.CAMERA)
            }
        }

        binding.btnBuscarAlmanaque.setOnClickListener { buscarEnAlmanaque() }
        binding.btnGuardar.setOnClickListener { guardarPlanta() }
    }

    private fun abrirCamaraSegura() {
        try {
            val photoFile = createImageFile()
            // CORRECCIÓN: Usamos 'packageName' directamente en lugar de BuildConfig
            // Esto evita errores si la clase BuildConfig no se ha generado
            val authority = "${packageName}.fileprovider"

            // FIX: Guardamos la URI en una variable local segura (no nullable)
            val uri = FileProvider.getUriForFile(this, authority, photoFile)

            // Asignamos a la variable global (nullable)
            photoURI = uri

            // Lanzamos la cámara usando la variable local segura
            takePictureCamera.launch(uri)
        } catch (ex: Exception) {
            Toast.makeText(this, "Error de cámara: ${ex.message}", Toast.LENGTH_LONG).show()
        }
    }

    @Throws(IOException::class)
    private fun createImageFile(): File {
        val timeStamp: String = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val storageDir: File? = getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        return File.createTempFile("JPEG_${timeStamp}_", ".jpg", storageDir)
    }

    private fun buscarEnAlmanaque() {
        val busqueda = binding.etNombre.text.toString().trim()
        val keyEncontrada = datosAlmanaque.keys.find { it.equals(busqueda, ignoreCase = true) }

        if (keyEncontrada != null) {
            val info = datosAlmanaque[keyEncontrada]!!
            if (info.esSol) binding.rbSol.isChecked = true else binding.rbSombra.isChecked = true
            binding.cbToxica.isChecked = info.esToxica
            binding.cardConsejo.visibility = View.VISIBLE
            binding.tvConsejoAlmanaque.text = "Dave dice: ${info.tip}"
            Toast.makeText(this, "¡Información encontrada!", Toast.LENGTH_SHORT).show()
        } else {
            binding.cardConsejo.visibility = View.GONE
            Toast.makeText(this, "No encontrado en Almanaque.", Toast.LENGTH_SHORT).show()
        }
    }

    private fun guardarPlanta() {
        val nombre = binding.etNombre.text.toString()
        if (nombre.isEmpty()) {
            Toast.makeText(this, "Falta el nombre", Toast.LENGTH_SHORT).show()
            return
        }
        val apodo = binding.etApodo.text.toString()
        val ubicacion = binding.spinnerUbicacion.selectedItem.toString()
        val esSol = binding.rbSol.isChecked
        val nivelLuz = if (esSol) "Alto (Sol)" else "Bajo (Sombra)"
        val esToxica = binding.cbToxica.isChecked

        // 1. Crear la entidad
        val nuevaPlanta = PlantaEntity(
            nombre = nombre,
            apodo = if (apodo.isEmpty()) "Recluta" else apodo,
            tipo = "General",
            ubicacion = ubicacion,
            nivelAgua = 100,
            nivelLuz = nivelLuz,
            esToxica = esToxica,
            imagenUri = imageUri?.toString(),
            fechaRiego = System.currentTimeMillis()
        )

        // 2. Guardar LOCAL (Room)
        plantaViewModel.insertar(nuevaPlanta)

        // 3. Guardar REMOTO (Backend Spring Boot)
        BackendClient.api.guardarPlanta(nuevaPlanta).enqueue(object : Callback<PlantaEntity> {
            override fun onResponse(call: Call<PlantaEntity>, response: Response<PlantaEntity>) {
                if (response.isSuccessful) {
                    // Si entra aquí, todo está perfecto
                } else {
                    // Si entra aquí, el servidor respondió con error (500, 404, etc)
                    runOnUiThread {
                        Toast.makeText(applicationContext, "Error servidor: ${response.code()}", Toast.LENGTH_LONG).show()
                    }
                }
            }
            override fun onFailure(call: Call<PlantaEntity>, t: Throwable) {
                // Si entra aquí, el celular NO pudo llegar a la PC
                runOnUiThread {
                    Toast.makeText(applicationContext, "Fallo conexión: ${t.message}", Toast.LENGTH_LONG).show()
                }
            }
        })

        Toast.makeText(this, "¡Planta registrada!", Toast.LENGTH_SHORT).show()
        finish()
    }
}