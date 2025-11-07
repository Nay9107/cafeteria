package com.example.micafeteria.Contract

import com.example.micafeteria.Model.cafeVariedad

interface cafeContractView {
    interface model{
        fun calcularTotal(cantidad: Int, precio: Double): Double
        fun validarStock(cantidad: Int, stock: Int): Boolean
    }
    interface view {
        fun mostrarDetallesCafe(cafe: cafeVariedad)
        fun mostrarError(mensaje: String)
        fun ocultarError()
        fun mostrarTotal(total: String)
    }

    interface presenter {
        fun cargarCafe(id: Int)
        fun cantidadModificada(cantidad: Int)
    }
}