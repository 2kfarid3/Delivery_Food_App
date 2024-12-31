package beu.edu.az.foodappmykotlin.service.cart

import beu.edu.az.foodappmykotlin.entity.CartItem

interface ICartItemService {
    fun addItemToCart(cartId: Long, productId: Long, quantity: Int)
    fun removeItemFromCart(cartId: Long, productId: Long)
    fun removeCartItemDirectly(cartId: Long, productId: Long)
    fun getCartItem(cartId: Long, productId: Long): CartItem
}