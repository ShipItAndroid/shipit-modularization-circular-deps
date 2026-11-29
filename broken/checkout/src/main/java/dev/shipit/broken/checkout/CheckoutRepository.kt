package dev.shipit.broken.checkout

import dev.shipit.broken.cart.CartRepository
import dev.shipit.broken.profile.Address

// The Order model lives in checkout, so anything that shows
// orders has to depend on the whole checkout feature.
data class Order(
    val id: String,
    val total: Int,
)

class CheckoutRepository(
    private val cart: CartRepository,
) {
    private val placed = mutableListOf(
        Order(id = "A-1001", total = 42),
        Order(id = "A-1002", total = 18),
    )

    fun total(): Int {
        return cart.items().sumOf { item -> item.price }
    }

    fun shipTo(): Address {
        return cart.shippingAddress()
    }

    fun placeOrder(): Order {
        val id = "A-${1001 + placed.size}"
        val order = Order(id = id, total = total())
        placed.add(order)
        return order
    }

    fun placedOrders(): List<Order> {
        return placed.toList()
    }
}
