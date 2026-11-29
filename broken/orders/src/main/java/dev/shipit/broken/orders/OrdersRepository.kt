package dev.shipit.broken.orders

import dev.shipit.broken.checkout.CheckoutRepository
import dev.shipit.broken.checkout.Order

class OrdersRepository(
    private val checkout: CheckoutRepository,
) {

    fun history(): List<Order> {
        return checkout.placedOrders()
    }
}
