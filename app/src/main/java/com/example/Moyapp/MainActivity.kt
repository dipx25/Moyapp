package com.example.Moyapp

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Referenciar los elementos de la vista
        val editTextNombre = findViewById<EditText>(R.id.editTextNombre)
        val editTextMatricula = findViewById<EditText>(R.id.editTextMatricula)
        val editTextCorreo = findViewById<EditText>(R.id.editTextCorreo)
        val buttonEnviar = findViewById<Button>(R.id.buttonEnviar)

        // 2. Configurar el listener del botón
        buttonEnviar.setOnClickListener {
            // 3. Obtener el texto de cada campo
            val nombre = editTextNombre.text.toString()
            val matricula = editTextMatricula.text.toString()
            val correo = editTextCorreo.text.toString()

            // 4. Crear un Intent para abrir DisplayActivity
            val intent = Intent(this, DisplayActivity::class.java)

            // 5. Adjuntar los datos al Intent usando "extras"
            intent.putExtra("EXTRA_NOMBRE", nombre)
            intent.putExtra("EXTRA_MATRICULA", matricula)
            intent.putExtra("EXTRA_CORREO", correo)

            // 6. Iniciar la nueva actividad
            startActivity(intent)
        }
    }
}