package com.example.login

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2

class SliderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.slider)

        val viewPager = findViewById<ViewPager2>(R.id.viewPager)

        val imagenes = listOf(
            R.drawable.imagen1,
            R.drawable.imagen2,
            R.drawable.imagen3
        )

        viewPager.adapter = adaptador(imagenes) { posicion ->
            println("Imagen en posición $posicion clickeada")
        }
    }
}
