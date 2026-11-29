package dev.shipit.fixed.search.impl

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.shipit.fixed.cart.api.CartApi

internal fun searchResults(cart: CartApi): List<String> {
    val inCart = cart.items().map { item -> item.name }
    return listOf("Trail shoes", "Wool socks", "Headlamp")
        .map { name ->
            if (name in inCart) {
                "$name (in cart)"
            } else {
                name
            }
        }
}

@Composable
fun SearchScreen(cart: CartApi) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        searchResults(cart).forEach { result ->
            Text(result, fontSize = 24.sp)
        }
    }
}
