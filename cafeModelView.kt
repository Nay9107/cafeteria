package com.example.micafeteria.Model

import com.example.micafeteria.Contract.cafeContractView
class cafeModelView: cafeContractView.model {
    override fun calcularTotal(cantidad: Int, precio: Double): Double{
        return cantidad*precio
    }

    override fun validarStock(cantidad: Int, stock: Int): Boolean {
        return cantidad<=stock
    }
}