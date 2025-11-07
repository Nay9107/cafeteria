package com.example.micafeteria.View

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.micafeteria.Contract.cafeContract
import com.example.micafeteria.Presenter.cafePresenter
import com.example.micafeteria.R
import android.view.View
import android.widget.AdapterView

class MainPresenter: AppCompatActivity(), cafeContract.view {
    private lateinit var spinner: Spinner
    private lateinit var btnVerDetalles: Button
    private lateinit var presentador: cafePresenter
    private var adapter: ArrayAdapter<String>? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        spinner = findViewById<Spinner>(R.id.spinnerCafes)
        btnVerDetalles = findViewById<Button>(R.id.btnDetalles)
        presentador = cafePresenter(this)

        presentador.cargarCafes()

        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                presentador.cafeSeleccionado(position)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                // No hacer nada
            }
        }

        btnVerDetalles.setOnClickListener {
            presentador.verDetalles()
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    override fun mostrarNombres(lista: List<String>) {
        adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, lista)
        adapter!!.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter
    }

    override fun navegarDetalle(idCafe: Int) {
        val intent = Intent(this, MainView::class.java)
        intent.putExtra("id_cafe", idCafe)
        startActivity(intent)
    }
}