package dev.shipit.fixed.checkout.impl

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.shipit.fixed.cart.api.CartApi
import dev.shipit.fixed.checkout.api.CheckoutApi
import dev.shipit.fixed.orders.api.Order
import dev.shipit.fixed.orders.api.OrdersApi
import dev.shipit.fixed.profile.api.ProfileApi

internal class DefaultCheckout(
    private val cart: CartApi,
    private val orders: OrdersApi,
) : CheckoutApi {

    override fun total(): Int {
        return cart.items().sumOf { item -> item.price }
    }

    override fun placeOrder(): String {
        val id = "A-${1001 + orders.history().size}"
        orders.record(Order(id = id, total = total()))
        return id
    }
}

fun createCheckoutApi(
    cart: CartApi,
    orders: OrdersApi,
): CheckoutApi {
    return DefaultCheckout(cart, orders)
}

@Composable
fun CheckoutScreen(
    checkout: CheckoutApi,
    profile: ProfileApi,
) {
    var lastOrder by remember { mutableStateOf("") }
    val address = profile.currentUser().address
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Total: €${checkout.total()}", fontSize = 28.sp)
        Text("Ship to ${address.street}", fontSize = 20.sp)
        Button(onClick = { lastOrder = checkout.placeOrder() }) {
            Text("Place order", fontSize = 22.sp)
        }
        if (lastOrder.isNotEmpty()) {
            Text("Placed $lastOrder", fontSize = 22.sp)
        }
    }
}
