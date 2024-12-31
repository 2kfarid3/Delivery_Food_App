package beu.edu.az.foodappmykotlin.service.cart

import beu.edu.az.foodappmykotlin.entity.Cart
import beu.edu.az.foodappmykotlin.exception.CartNotFoundException
import beu.edu.az.foodappmykotlin.repository.CartItemRepository
import beu.edu.az.foodappmykotlin.repository.CartRepository
import org.springframework.stereotype.Service
import java.math.BigDecimal

@Service
class CartService(private val cartRepository: CartRepository,
                  private val cartItemRepository: CartItemRepository): ICartService {

    override fun getCart(id: Long): Cart {
        val cart = cartRepository.getCartById(id)
            .orElseThrow { CartNotFoundException("Cart $id not found") }
        cart.updateTotalAmount()
        return cartRepository.save(cart)
    }

    override fun clearCart(id: Long) {
        val cart = cartRepository.findById(id)
            .orElseThrow { CartNotFoundException("Cart $id not found") }

        cartItemRepository.deleteAllByCartId(cart.id!!)
        cart.items.clear()
        cartRepository.delete(cart)
    }

    override fun getTotalPrice(id: Long): BigDecimal {
        val cart = getCart(id)
        cart.updateTotalAmount()
        return cart.totalAmount
    }
}