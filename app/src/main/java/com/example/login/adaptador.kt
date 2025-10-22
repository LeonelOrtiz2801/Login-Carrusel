package com.example.login

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView

class adaptador(
    private val imagenes: List<Int>,
    private val onImageClick: (Int) -> Unit
) : RecyclerView.Adapter<adaptador.ImageViewHolder>() {

    inner class ImageViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imagen = itemView.findViewById<ImageView>(R.id.imageView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ImageViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_imagen, parent, false)
        return ImageViewHolder(vista)
    }

    override fun onBindViewHolder(holder: ImageViewHolder, position: Int) {
        holder.imagen.setImageResource(imagenes[position])
        holder.imagen.setOnClickListener { onImageClick(position) }
    }

    override fun getItemCount(): Int = imagenes.size
}