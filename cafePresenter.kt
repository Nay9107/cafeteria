package com.example.micafeteria.Presenter

import com.example.micafeteria.Contract.cafeContract
import com.example.micafeteria.Model.cafeModel
import com.example.micafeteria.Model.cafeVariedad
class cafePresenter(private val view: cafeContract.view): cafeContract.presenter {
    private val repos = cafeModel()
    private var lista = listOf<cafeVariedad>()
    private var cafeSeleccionado :Int? = null

    override fun cargarCafes() {
        lista = repos.obtenerVariedades()
        val nom = lista.map { it.nombre }
        view.mostrarNombres(nom)
    }
    override fun cafeSeleccionado(posicion: Int) {
        cafeSeleccionado=lista[posicion].id
    }

    override fun verDetalles() {
        cafeSeleccionado?.let {
            view.navegarDetalle(it)
        }
    }
}