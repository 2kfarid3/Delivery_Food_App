package beu.edu.az.foodappmykotlin.service.cart

import beu.edu.az.foodappmykotlin.entity.Cart
import beu.edu.az.foodappmykotlin.entity.CartItem

interface ICartItemService {
    fun addItemToCart(cartId: Long, productId: Long, quantity: Int): Cart
    fun removeItemFromCart(cartId: Long, productId: Long): Cart
    fun removeCartItemDirectly(cartId: Long, productId: Long): Cart
    fun getCartItem(cartId: Long, productId: Long): CartItem
}