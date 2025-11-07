package com.example.micafeteria.Model

import com.example.micafeteria.Contract.cafeContract
class cafeModel: cafeContract.model {
    override fun obtenerVariedades(): List<cafeVariedad> {
        return listOf(
            cafeVariedad(1,"Capuccino","Espresso, leche vaporizada y abundante espuma.", 3.25, 75)
        )
    }

    override fun obtenerId(id: Int): cafeVariedad? {
        return obtenerVariedades().find{it.id== id}
    }
}