package dev.shipit.broken.orders

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun OrdersScreen(repository: OrdersRepository) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        repository.history().forEach { order ->
            Text("${order.id}: €${order.total}", fontSize = 24.sp)
        }
    }
}
