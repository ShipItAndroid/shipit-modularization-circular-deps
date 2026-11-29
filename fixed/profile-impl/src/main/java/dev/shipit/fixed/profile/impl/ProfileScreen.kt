package dev.shipit.fixed.profile.impl

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.shipit.fixed.orders.api.OrdersApi
import dev.shipit.fixed.profile.api.ProfileApi

@Composable
fun ProfileScreen(
    profile: ProfileApi,
    orders: OrdersApi,
) {
    val user = profile.currentUser()
    val recentCount = orders.history().size
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(user.name, fontSize = 30.sp)
        Text(user.address.street, fontSize = 22.sp)
        Text(user.address.city, fontSize = 22.sp)
        Text(
            text = "Recent orders: $recentCount",
            fontSize = 22.sp,
            color = Color(0xFFB9F6CA),
        )
        Text(
            text = "Read through :fixed:orders-api. " +
                "No cycle: api modules depend on nothing.",
            fontSize = 18.sp,
        )
    }
}
