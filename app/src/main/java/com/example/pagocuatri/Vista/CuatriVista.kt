package com.example.pagocuatri.Vista

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.pagocuatri.Contrato.ContratoCuatri
import com.example.pagocuatri.Presentador.CuatriPresentador
import com.example.pagocuatri.R

class CuatriVista : AppCompatActivity(), ContratoCuatri.vista {

    private lateinit var presenter: ContratoCuatri.presentador
    private lateinit var etNombre: EditText
    private lateinit var etPromedio: EditText
    private lateinit var spCarrera: Spinner
    private var nombreGlobal = ""
    private var carreraGlobal = ""


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        etNombre = findViewById(R.id.etNombre)
        etPromedio = findViewById(R.id.etPromedio)
        spCarrera = findViewById(R.id.spCarrera)
        val btnPagar = findViewById<Button>(R.id.btnPagar)


        //inicializar el presentador
        presenter = CuatriPresentador(this)

        val opciones = arrayOf("TIC","Administración",
            "Contaduría",
            "Gastronomia",
            "Mecatrónica")

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, opciones)
        spCarrera.adapter = adapter

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        btnPagar.setOnClickListener {
            val nombre = etNombre.text.toString()
            val promText = etPromedio.text.toString()
            val carrera = spCarrera.selectedItem.toString()

            if (nombre.isNotEmpty() && promText.isNotEmpty()) {
                nombreGlobal = nombre
                carreraGlobal = carrera
                presenter.pagoCuatri(promText.toFloat())
            }

        }

    }

    override fun showPago(pago: Float)
    {
        val intent = Intent(this, ReciboPagar::class.java)
        intent.putExtra("nombre", nombreGlobal)
        intent.putExtra("carrera", carreraGlobal)
        intent.putExtra("total", pago.toDouble())
        startActivity(intent)
    }

    override fun showError(msg: String)
    {
        Toast.makeText(this, msg, Toast.LENGTH_LONG).show()
    }
}