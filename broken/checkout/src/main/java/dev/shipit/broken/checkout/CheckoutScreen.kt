package dev.shipit.broken.checkout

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

@Composable
fun CheckoutScreen(repository: CheckoutRepository) {
    var lastOrder by remember { mutableStateOf("") }
    val address = repository.shipTo()
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Total: €${repository.total()}", fontSize = 28.sp)
        Text("Ship to ${address.street}", fontSize = 20.sp)
        Button(onClick = { lastOrder = repository.placeOrder().id }) {
            Text("Place order", fontSize = 22.sp)
        }
        if (lastOrder.isNotEmpty()) {
            Text("Placed $lastOrder", fontSize = 22.sp)
        }
    }
}
