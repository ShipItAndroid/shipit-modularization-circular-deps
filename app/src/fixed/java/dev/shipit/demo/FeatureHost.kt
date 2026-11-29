package dev.shipit.demo

import androidx.compose.runtime.Composable
import dev.shipit.fixed.cart.impl.CartScreen
import dev.shipit.fixed.cart.impl.createCartApi
import dev.shipit.fixed.checkout.impl.CheckoutScreen
import dev.shipit.fixed.checkout.impl.createCheckoutApi
import dev.shipit.fixed.orders.impl.OrdersScreen
import dev.shipit.fixed.orders.impl.createOrdersApi
import dev.shipit.fixed.profile.impl.ProfileScreen
import dev.shipit.fixed.profile.impl.createProfileApi
import dev.shipit.fixed.search.impl.SearchScreen

object FeatureHost {
    // Only :app sees every impl, so only :app wires them together.
    private val orders = createOrdersApi()
    private val profile = createProfileApi()
    private val cart = createCartApi()
    private val checkout = createCheckoutApi(cart, orders)

    // Mirrors the dependencies blocks in fixed/*/build.gradle.kts.
    private val modules = listOf(
        ":fixed:profile-impl",
        ":fixed:profile-api",
        ":fixed:cart-impl",
        ":fixed:cart-api",
        ":fixed:checkout-impl",
        ":fixed:checkout-api",
        ":fixed:orders-impl",
        ":fixed:orders-api",
        ":fixed:search-impl",
        ":app",
    )

    val graph = ModuleGraph(
        modules = modules,
        edges = fixedEdges(modules),
    )

    @Composable
    fun Screen(feature: Feature) {
        when (feature) {
            Feature.PROFILE -> ProfileScreen(profile, orders)
            Feature.CART -> CartScreen(cart, profile)
            Feature.CHECKOUT -> CheckoutScreen(checkout, profile)
            Feature.ORDERS -> OrdersScreen(orders)
            Feature.SEARCH -> SearchScreen(cart)
        }
    }
}

private fun fixedEdges(modules: List<String>): List<Edge> {
    val impl = DepKind.IMPLEMENTATION
    val features = listOf(
        Edge(":fixed:profile-impl", ":fixed:profile-api", impl),
        Edge(":fixed:profile-impl", ":fixed:orders-api", impl),
        Edge(":fixed:cart-impl", ":fixed:cart-api", impl),
        Edge(":fixed:cart-impl", ":fixed:profile-api", impl),
        Edge(":fixed:checkout-impl", ":fixed:checkout-api", impl),
        Edge(":fixed:checkout-impl", ":fixed:cart-api", impl),
        Edge(":fixed:checkout-impl", ":fixed:profile-api", impl),
        Edge(":fixed:checkout-impl", ":fixed:orders-api", impl),
        Edge(":fixed:orders-impl", ":fixed:orders-api", impl),
        Edge(":fixed:search-impl", ":fixed:cart-api", impl),
    )
    val app = modules
        .filter { module -> module != ":app" }
        .map { module -> Edge(":app", module, impl) }
    return features + app
}
