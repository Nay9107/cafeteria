package com.example.micafeteria.Contract

import com.example.micafeteria.Model.cafeVariedad

interface cafeContract {
    interface model{
        fun obtenerVariedades(): List<cafeVariedad>
        fun obtenerId(id: Int): cafeVariedad?
    }
    interface view {
        fun mostrarNombres(lista: List<String>)
        fun navegarDetalle(idCafe: Int)
    }
    interface presenter {
        fun cargarCafes()
        fun cafeSeleccionado(posicion: Int)
        fun verDetalles()
    }
}