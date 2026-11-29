package dev.shipit.fixed.checkout.api

interface CheckoutApi {
    fun total(): Int

    fun placeOrder(): String
}
