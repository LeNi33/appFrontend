package com.example.jardinpvz.ui.dashboard


import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.jardinpvz.data.local.entity.PlantaEntity
import com.example.jardinpvz.databinding.ItemPlantaBinding

class PlantaAdapter(private val onPlantaClicked: (PlantaEntity) -> Unit) :
    ListAdapter<PlantaEntity, PlantaAdapter.PlantaViewHolder>(PlantaComparator()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlantaViewHolder {
        val binding = ItemPlantaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PlantaViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PlantaViewHolder, position: Int) {
        val current = getItem(position)
        holder.bind(current)
    }

    inner class PlantaViewHolder(private val binding: ItemPlantaBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(planta: PlantaEntity) {
            binding.tvNombrePlanta.text = planta.nombre
            binding.tvUbicacion.text = planta.ubicacion

            // Aquí más adelante cargaremos la foto real con Glide
            // Glide.with(binding.root).load(planta.imagenUri).into(binding.ivPlantaFoto)

            binding.root.setOnClickListener {
                onPlantaClicked(planta) // Al hacer click, abrimos detalle
            }
        }
    }

    class PlantaComparator : DiffUtil.ItemCallback<PlantaEntity>() {
        override fun areItemsTheSame(oldItem: PlantaEntity, newItem: PlantaEntity): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: PlantaEntity, newItem: PlantaEntity): Boolean {
            return oldItem == newItem
        }
    }
}