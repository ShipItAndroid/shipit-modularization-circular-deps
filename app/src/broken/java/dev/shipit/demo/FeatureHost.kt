package dev.shipit.demo

import androidx.compose.runtime.Composable
import dev.shipit.broken.cart.CartRepository
import dev.shipit.broken.cart.CartScreen
import dev.shipit.broken.checkout.CheckoutRepository
import dev.shipit.broken.checkout.CheckoutScreen
import dev.shipit.broken.orders.OrdersRepository
import dev.shipit.broken.orders.OrdersScreen
import dev.shipit.broken.profile.ProfileRepository
import dev.shipit.broken.profile.ProfileScreen
import dev.shipit.broken.search.SearchRepository
import dev.shipit.broken.search.SearchScreen

object FeatureHost {
    private val profile = ProfileRepository()
    private val cart = CartRepository(profile)
    private val checkout = CheckoutRepository(cart)
    private val orders = OrdersRepository(checkout)
    private val search = SearchRepository(cart)

    // Mirrors the dependencies blocks in broken/*/build.gradle.kts.
    val graph = ModuleGraph(
        modules = listOf(
            ":broken:profile",
            ":broken:cart",
            ":broken:checkout",
            ":broken:orders",
            ":broken:search",
            ":app",
        ),
        edges = listOf(
            Edge(":broken:cart", ":broken:profile", DepKind.API),
            Edge(":broken:checkout", ":broken:cart", DepKind.API),
            Edge(":broken:orders", ":broken:checkout", DepKind.API),
            Edge(":broken:search", ":broken:cart", DepKind.API),
            Edge(":app", ":broken:profile", DepKind.IMPLEMENTATION),
            Edge(":app", ":broken:cart", DepKind.IMPLEMENTATION),
            Edge(":app", ":broken:checkout", DepKind.IMPLEMENTATION),
            Edge(":app", ":broken:orders", DepKind.IMPLEMENTATION),
            Edge(":app", ":broken:search", DepKind.IMPLEMENTATION),
        ),
    )

    @Composable
    fun Screen(feature: Feature) {
        when (feature) {
            Feature.PROFILE -> ProfileScreen(profile)
            Feature.CART -> CartScreen(cart)
            Feature.CHECKOUT -> CheckoutScreen(checkout)
            Feature.ORDERS -> OrdersScreen(orders)
            Feature.SEARCH -> SearchScreen(search)
        }
    }
}
