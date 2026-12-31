package cl.iplacex.pedidorestaurante

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import cl.iplacex.pedidorestaurante.modelo.CuentaMesa
import cl.iplacex.pedidorestaurante.modelo.ItemMenu
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val cuenta = CuentaMesa(1)
    private val pastel = cuenta.agregarItem(ItemMenu("Pastel de Choclo", 12000), 0)
    private val cazuela = cuenta.agregarItem(ItemMenu("Cazuela", 10000), 0)

    // Formato de moneda chilena sin decimales.
    private val formatoMoneda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CL")).apply {
        minimumFractionDigits = 0
        maximumFractionDigits = 0
    }

    private lateinit var cantidadPastel: EditText
    private lateinit var cantidadCazuela: EditText
    private lateinit var subtotalPastel: TextView
    private lateinit var subtotalCazuela: TextView
    private lateinit var totalComida: TextView
    private lateinit var montoPropina: TextView
    private lateinit var totalFinal: TextView
    private lateinit var switchPropina: Switch

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Vincula las vistas XML con el código Kotlin.
        cantidadPastel = findViewById(R.id.cantidadPastel)
        cantidadCazuela = findViewById(R.id.cantidadCazuela)
        subtotalPastel = findViewById(R.id.subtotalPastel)
        subtotalCazuela = findViewById(R.id.subtotalCazuela)
        totalComida = findViewById(R.id.totalComida)
        montoPropina = findViewById(R.id.montoPropina)
        totalFinal = findViewById(R.id.totalFinal)
        switchPropina = findViewById(R.id.switchPropina)

        findViewById<TextView>(R.id.nombrePastel).text = pastel.itemMenu.nombre
        findViewById<TextView>(R.id.nombreCazuela).text = cazuela.itemMenu.nombre
        findViewById<TextView>(R.id.precioPastel).text =
            getString(R.string.precio_unitario, formatoMoneda.format(pastel.itemMenu.precio))
        findViewById<TextView>(R.id.precioCazuela).text =
            getString(R.string.precio_unitario, formatoMoneda.format(cazuela.itemMenu.precio))

        // Cada cambio en una cantidad o en la propina actualiza toda la cuenta.
        observarCantidad(cantidadPastel)
        observarCantidad(cantidadCazuela)
        switchPropina.setOnCheckedChangeListener { _, _ ->
            actualizarMontos()
        }

        actualizarMontos()
    }

    private fun observarCantidad(campo: EditText) {
        campo.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                actualizarMontos()
            }

            override fun afterTextChanged(s: Editable?) {
            }
        })
    }

    private fun leerCantidad(campo: EditText): Int {
        // Si se borra el contenido, se considera una cantidad igual a cero.
        return campo.text.toString().toIntOrNull() ?: 0
    }

    private fun actualizarMontos() {
        pastel.cantidad = leerCantidad(cantidadPastel)
        cazuela.cantidad = leerCantidad(cantidadCazuela)
        cuenta.aceptaPropina = switchPropina.isChecked

        subtotalPastel.text = formatoMoneda.format(pastel.calcularSubtotal())
        subtotalCazuela.text = formatoMoneda.format(cazuela.calcularSubtotal())
        totalComida.text = formatoMoneda.format(cuenta.calcularTotalSinPropina())
        montoPropina.text = formatoMoneda.format(cuenta.calcularPropina())
        totalFinal.text = formatoMoneda.format(cuenta.calcularTotalConPropina())
    }
}
