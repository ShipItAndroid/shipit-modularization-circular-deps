package dev.shipit.fixed.cart.api

data class CartItem(
    val name: String,
    val price: Int,
)

interface CartApi {
    fun items(): List<CartItem>
}
