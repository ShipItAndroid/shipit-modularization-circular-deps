package dev.shipit.fixed.cart.impl

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.shipit.fixed.cart.api.CartApi
import dev.shipit.fixed.cart.api.CartItem
import dev.shipit.fixed.profile.api.ProfileApi

internal class DefaultCart : CartApi {

    override fun items(): List<CartItem> {
        return listOf(
            CartItem(name = "Trail shoes", price = 89),
            CartItem(name = "Rain jacket", price = 120),
        )
    }
}

fun createCartApi(): CartApi {
    return DefaultCart()
}

@Composable
fun CartScreen(
    cart: CartApi,
    profile: ProfileApi,
) {
    val address = profile.currentUser().address
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        cart.items().forEach { item ->
            Text("${item.name}: €${item.price}", fontSize = 24.sp)
        }
        Text(
            text = "Ship to ${address.street}, ${address.city}",
            fontSize = 20.sp,
        )
    }
}
