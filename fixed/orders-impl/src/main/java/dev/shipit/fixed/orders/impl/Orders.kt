package dev.shipit.fixed.orders.impl

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.shipit.fixed.orders.api.Order
import dev.shipit.fixed.orders.api.OrdersApi

internal class InMemoryOrders : OrdersApi {
    private val placed = mutableListOf(
        Order(id = "A-1001", total = 42),
        Order(id = "A-1002", total = 18),
    )

    override fun history(): List<Order> {
        return placed.toList()
    }

    override fun record(order: Order) {
        placed.add(order)
    }
}

fun createOrdersApi(): OrdersApi {
    return InMemoryOrders()
}

@Composable
fun OrdersScreen(orders: OrdersApi) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        orders.history().forEach { order ->
            Text("${order.id}: €${order.total}", fontSize = 24.sp)
        }
    }
}
