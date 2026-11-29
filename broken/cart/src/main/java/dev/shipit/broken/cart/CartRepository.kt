package dev.shipit.broken.cart

import dev.shipit.broken.profile.Address
import dev.shipit.broken.profile.ProfileRepository

data class CartItem(
    val name: String,
    val price: Int,
)

private val demoItems = listOf(
    CartItem(name = "Trail shoes", price = 89),
    CartItem(name = "Rain jacket", price = 120),
)

class CartRepository(
    private val profile: ProfileRepository,
) {

    fun shippingAddress(): Address {
        return profile.currentUser().address
    }

    fun items(): List<CartItem> {
        return demoItems
    }
}
