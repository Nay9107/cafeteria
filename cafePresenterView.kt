package com.example.micafeteria.Presenter

import com.example.micafeteria.Contract.cafeContractView
import com.example.micafeteria.Model.cafeModel
import com.example.micafeteria.Model.cafeModelView
import com.example.micafeteria.Model.cafeVariedad
class cafePresenterView(private val view: cafeContractView.view): cafeContractView.presenter {
    private val repos = cafeModel()
    private val modeloView: cafeContractView.model= cafeModelView()
    var cafe :cafeVariedad? = null

    override fun cargarCafe(id: Int) {
        cafe = repos.obtenerId(id)
        cafe?.let { view.mostrarDetallesCafe(it) }
    }

    override fun cantidadModificada(cantidad: Int) {
        cafe?.let { cafe ->
            if (!modeloView.validarStock(cantidad,cafe.stock)){
                view.mostrarError("El stock es insuficiente, actualmente contamos con ${cafe.stock}")
                view.mostrarTotal("0.00")
            }
            else{
                val total = modeloView.calcularTotal(cantidad,cafe.precio)
                view.ocultarError()
                view.mostrarTotal("$%.2f".format(total))
            }
        }
    }
}