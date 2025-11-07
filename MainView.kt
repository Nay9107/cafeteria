package com.example.micafeteria.View

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.micafeteria.Contract.cafeContractView
import com.example.micafeteria.Model.cafeVariedad
import com.example.micafeteria.Presenter.cafePresenterView

class MainView: AppCompatActivity(), cafeContractView.view {
    private lateinit var presentador: cafeContractView.presenter

    private lateinit var txtNombre: TextView
    private lateinit var txtDescripcion: TextView
    private lateinit var txtPrecio: TextView
    private lateinit var txtStock: TextView
    private lateinit var txtTotal: TextView
    private lateinit var txtError: TextView
    private lateinit var edtCantidad: EditText
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_view)

        txtNombre = findViewById<TextView>(R.id.edtNombre)
        txtDescripcion=findViewById<TextView>(R.id.edtDescripcion)
        txtPrecio=findViewById <TextView>(R.id.edtPrecio)
        txtStock=findViewById<TextView>(R.id.edtStock)
        txtTotal= findViewById<TextView>(R.id.edtPrecioFinal)
        txtError = findViewById<TextView>(R.id.edtError)
        edtCantidad = findViewById<EditText>(R.id.edtcantidad)

        presentador = cafePresenterView(this)

        val idCafe = intent.getIntExtra("id_cafe", -1)
        presentador.cargarCafe(idCafe)

        edtCantidad.addTextChangedListener(object : TextWatcher {
            override fun afterTextChanged(s: Editable?) {
                val cantidad = s.toString().toIntOrNull() ?: 0
                presentador.cantidadModificada(cantidad)
            }
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
        })

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    override fun mostrarDetallesCafe(cafe: cafeVariedad) {
        txtNombre.text = cafe.nombre
        txtDescripcion.text = cafe.descripcion
        txtPrecio.text = "Precio: $${cafe.precio}"
        txtStock.text = "Stock: ${cafe.stock}"
    }

    override fun mostrarError(mensaje: String) {
        txtError.text = mensaje
        txtError.visibility = TextView.VISIBLE
    }

    override fun ocultarError() {
        txtError.visibility = TextView.GONE
    }

    override fun mostrarTotal(total: String) {
        txtTotal.text = "Total a pagar: $total"
    }
}