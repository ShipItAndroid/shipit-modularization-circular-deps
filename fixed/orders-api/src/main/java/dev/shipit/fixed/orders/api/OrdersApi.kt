package dev.shipit.fixed.orders.api

// The Order model moved out of checkout and into the orders
// contract, so reading orders no longer drags in checkout.
data class Order(
    val id: String,
    val total: Int,
)

interface OrdersApi {
    fun history(): List<Order>

    fun record(order: Order)
}
