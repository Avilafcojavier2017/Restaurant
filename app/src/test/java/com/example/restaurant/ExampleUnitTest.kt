package com.example.restaurant

import com.example.restaurant.model.CuentaMesa
import com.example.restaurant.model.ItemMenu
import org.junit.Test

class ExampleUnitTest {

    @Test
    fun probarCuentaMesa() {
        val pastel = ItemMenu("Pastel de Choclo", 12000)
        val cazuela = ItemMenu("Cazuela", 10000)
        val cuenta = CuentaMesa(1)

        cuenta.agregarItem(pastel, 3)
        cuenta.agregarItem(cazuela, 1)

        println("Total sin propina: ${cuenta.calcularTotalSinPropina()}")
        println("Propina: ${cuenta.calcularPropina()}")
        println("Total con propina: ${cuenta.calcularTotalConPropina()}")
    }
}
