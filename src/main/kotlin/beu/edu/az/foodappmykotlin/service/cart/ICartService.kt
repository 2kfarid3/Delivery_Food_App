package beu.edu.az.foodappmykotlin.service.cart

import beu.edu.az.foodappmykotlin.entity.Cart
import java.math.BigDecimal

interface ICartService {
    fun getCart(id: Long): Cart
    fun clearCart(id: Long)
    fun getTotalPrice(id: Long): BigDecimal
}