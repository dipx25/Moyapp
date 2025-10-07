package com.example.Moyapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView


class DisplayActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_display)

        // 1. Referenciar los TextViews de la vista
        val textViewNombre = findViewById<TextView>(R.id.textViewNombreMostrado)
        val textViewMatricula = findViewById<TextView>(R.id.textViewMatriculaMostrada)
        val textViewCorreo = findViewById<TextView>(R.id.textViewCorreoMostrado)

        // 2. Obtener los datos "extras" que nos envió el Intent
        val nombre = intent.getStringExtra("EXTRA_NOMBRE")
        val matricula = intent.getStringExtra("EXTRA_MATRICULA")
        val correo = intent.getStringExtra("EXTRA_CORREO")

        // 3. Mostrar los datos en los TextViews
        textViewNombre.text = "Nombre: $nombre"
        textViewMatricula.text = "Matrícula: $matricula"
        textViewCorreo.text = "Correo: $correo"
    }
}