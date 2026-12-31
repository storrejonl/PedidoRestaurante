package cl.iplacex.pedidorestaurante.modelo

// Guarda el plato solicitado y la cantidad que consume la mesa.
class ItemMesa(
    val itemMenu: ItemMenu,
    var cantidad: Int
) {
    fun calcularSubtotal(): Int {
        return itemMenu.precio * cantidad
    }
}
