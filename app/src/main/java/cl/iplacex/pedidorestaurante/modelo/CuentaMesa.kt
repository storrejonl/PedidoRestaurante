package cl.iplacex.pedidorestaurante.modelo

// Administra los platos solicitados por una mesa y calcula sus montos.
class CuentaMesa(val mesa: Int) {
    private val items: MutableList<ItemMesa> = mutableListOf()
    var aceptaPropina: Boolean = false

    // Las dos formas de agregar un ítem reutilizan la misma lista.
    fun agregarItem(itemMenu: ItemMenu, cantidad: Int): ItemMesa {
        val itemMesa = ItemMesa(itemMenu, cantidad)
        agregarItem(itemMesa)
        return itemMesa
    }

    fun agregarItem(itemMesa: ItemMesa) {
        items.add(itemMesa)
    }

    fun calcularTotalSinPropina(): Int {
        var total = 0

        for (item in items) {
            total += item.calcularSubtotal()
        }

        return total
    }

    fun calcularPropina(): Int {
        // Los precios del menú son múltiplos de diez, por lo que el
        // cálculo del 10 % es exacto en pesos enteros.
        return if (aceptaPropina) calcularTotalSinPropina() / 10 else 0
    }

    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}
