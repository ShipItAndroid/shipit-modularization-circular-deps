package dev.shipit.broken.search

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.shipit.broken.cart.CartRepository

class SearchRepository(
    private val cart: CartRepository,
) {

    fun results(): List<String> {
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
}

@Composable
fun SearchScreen(repository: SearchRepository) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        repository.results().forEach { result ->
            Text(result, fontSize = 24.sp)
        }
    }
}
