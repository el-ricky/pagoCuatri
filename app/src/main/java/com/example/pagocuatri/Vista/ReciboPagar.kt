package com.example.pagocuatri.Vista

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.pagocuatri.R

class ReciboPagar : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_recibo_pagar)

        // Referencias a los componentes del XML
        val tvNombre = findViewById<TextView>(R.id.tvNombre)
        val tvCarrera = findViewById<TextView>(R.id.tvCarrera)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)

        // Recuperar datos del Intent que viene de CuatriVista
        val bundle = intent
        val nombre = bundle.getStringExtra("nombre")
        val carrera = bundle.getStringExtra("carrera")
        val total = bundle.getDoubleExtra("total", 0.0)

        // Mostrar los valores recibidos
        tvNombre.text = "Nombre: $nombre"
        tvCarrera.text = "Carrera: $carrera"
        tvTotal.text = "Total a pagar: $%.2f".format(total)

        // Botón para cerrar la vista y regresar
        btnRegresar.setOnClickListener {
            finish() // Cierra esta pantalla y vuelve a CuatriVista
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}