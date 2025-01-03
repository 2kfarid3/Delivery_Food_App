package beu.edu.az.foodappmykotlin.service.cart

import beu.edu.az.foodappmykotlin.entity.Cart
import java.math.BigDecimal

interface ICartService {
    fun getCart(cartId: Long): Cart
    fun clearCart(cartId: Long)
    fun getTotalPrice(cartId: Long): BigDecimal
    fun initializeNewCart(): Long
    fun getCartByUserId(userId: Long): Cart
}