package dev.shipit.broken.cart

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CartScreen(repository: CartRepository) {
    val address = repository.shippingAddress()
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        repository.items().forEach { item ->
            Text("${item.name}: €${item.price}", fontSize = 24.sp)
        }
        Text(
            text = "Ship to ${address.street}, ${address.city}",
            fontSize = 20.sp,
        )
    }
}
