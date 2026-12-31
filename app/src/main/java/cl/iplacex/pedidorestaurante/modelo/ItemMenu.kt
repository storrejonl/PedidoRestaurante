package cl.iplacex.pedidorestaurante.modelo

// Representa un plato disponible en el menú. El precio está en pesos chilenos.
data class ItemMenu(
    val nombre: String,
    val precio: Int
)
