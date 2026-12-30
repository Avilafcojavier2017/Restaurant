
package com.example.restaurant

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.restaurant.model.CuentaMesa
import com.example.restaurant.model.ItemMenu
import com.example.restaurant.model.ItemMesa
import java.text.NumberFormat
import java.util.Currency
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Declaración de los elementos de la pantalla

    private lateinit var edtCantidadPastel: EditText
    private lateinit var edtCantidadCazuela: EditText

    private lateinit var txtSubtotalPastel: TextView
    private lateinit var txtSubtotalCazuela: TextView
    private lateinit var txtTotalComida: TextView
    private lateinit var txtMontoPropina: TextView
    private lateinit var txtTotalFinal: TextView

    private lateinit var switchPropina: Switch

    // Objetos del modelo

    private lateinit var pastel: ItemMenu
    private lateinit var cazuela: ItemMenu

    private lateinit var itemPastel: ItemMesa
    private lateinit var itemCazuela: ItemMesa

    private lateinit var cuenta: CuentaMesa

    // Formato monetario chileno

    private val formatoMoneda: NumberFormat =
        NumberFormat.getCurrencyInstance(Locale("es", "CL")).apply {
            currency = Currency.getInstance("CLP")
            maximumFractionDigits = 0
            minimumFractionDigits = 0
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Inicializar las vistas

        inicializarVistas()

        // 2. Crear los platos del menú

        pastel = ItemMenu("Pastel de Choclo", 12000)
        cazuela = ItemMenu("Cazuela", 10000)

        // 3. Crear los elementos de la mesa

        itemPastel = ItemMesa(pastel, 0)
        itemCazuela = ItemMesa(cazuela, 0)

        // 4. Crear la cuenta de la mesa

        cuenta = CuentaMesa(1)

        cuenta.agregarItem(itemPastel)
        cuenta.agregarItem(itemCazuela)

        // 5. Configurar los eventos

        configurarEventos()

        // 6. Mostrar los valores iniciales

        actualizarTotales()
    }

    private fun inicializarVistas() {

        edtCantidadPastel = findViewById(R.id.edtCantidadPastel)
        edtCantidadCazuela = findViewById(R.id.edtCantidadCazuela)

        txtSubtotalPastel = findViewById(R.id.txtSubtotalPastel)
        txtSubtotalCazuela = findViewById(R.id.txtSubtotalCazuela)

        txtTotalComida = findViewById(R.id.txtTotalComida)
        txtMontoPropina = findViewById(R.id.txtMontoPropina)
        txtTotalFinal = findViewById(R.id.txtTotalFinal)

        switchPropina = findViewById(R.id.switchPropina)
    }

    private fun configurarEventos() {

        // Evento para detectar cambios en la cantidad de Pastel de Choclo

        edtCantidadPastel.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
            }

            override fun afterTextChanged(s: Editable?) {

                val cantidad = s.toString().toIntOrNull() ?: 0

                itemPastel.cantidad = cantidad

                actualizarTotales()
            }
        })

        // Evento para detectar cambios en la cantidad de Cazuela

        edtCantidadCazuela.addTextChangedListener(object : TextWatcher {

            override fun beforeTextChanged(
                s: CharSequence?,
                start: Int,
                count: Int,
                after: Int
            ) {
            }

            override fun onTextChanged(
                s: CharSequence?,
                start: Int,
                before: Int,
                count: Int
            ) {
            }

            override fun afterTextChanged(s: Editable?) {

                val cantidad = s.toString().toIntOrNull() ?: 0

                itemCazuela.cantidad = cantidad

                actualizarTotales()
            }
        })

        // Evento para activar o desactivar la propina

        switchPropina.setOnCheckedChangeListener { _, isChecked ->

            cuenta.aceptaPropina = isChecked

            actualizarTotales()
        }

        // Configurar el estado inicial de la propina

        cuenta.aceptaPropina = switchPropina.isChecked
    }

    private fun actualizarTotales() {

        // Calcular subtotales individuales

        val subtotalPastel = itemPastel.calcularSubtotal()
        val subtotalCazuela = itemCazuela.calcularSubtotal()

        // Calcular el total de comida

        val totalComida = cuenta.calcularTotalSinPropina()

        // Calcular la propina

        val propina = cuenta.calcularPropina()

        // Calcular el total final

        val totalFinal = cuenta.calcularTotalConPropina()

        // Mostrar los resultados en pantalla

        txtSubtotalPastel.text =
            "Subtotal: ${formatoMoneda.format(subtotalPastel)}"

        txtSubtotalCazuela.text =
            "Subtotal: ${formatoMoneda.format(subtotalCazuela)}"

        txtTotalComida.text =
            formatoMoneda.format(totalComida)

        txtMontoPropina.text =
            formatoMoneda.format(propina)

        txtTotalFinal.text =
            formatoMoneda.format(totalFinal)
    }
}
