package beu.edu.az.foodappmykotlin.service.cart

import beu.edu.az.foodappmykotlin.entity.Cart
import beu.edu.az.foodappmykotlin.exception.CartNotFoundException
import beu.edu.az.foodappmykotlin.repository.CartItemRepository
import beu.edu.az.foodappmykotlin.repository.CartRepository
import org.hibernate.query.sqm.tree.SqmNode.log
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal

@Service
class CartService(private val cartRepository: CartRepository,
                  private val cartItemRepository: CartItemRepository): ICartService {

    override fun getCart(cartId: Long): Cart {
        val cart = cartRepository.getCartById(cartId)
            .orElseThrow { CartNotFoundException("Cart $cartId not found") }
        cart.updateTotalAmount()
        return cartRepository.save(cart)
    }

    override fun clearCart(cartId: Long) {
        log.info("Clearing cart with ID: $cartId")
        val cart = cartRepository.findById(cartId)
            .orElseThrow { CartNotFoundException("Cart $cartId not found") }

        log.info("Cart found: $cart")

        if (cart.items.isNotEmpty()) {
            cartItemRepository.deleteAll(cart.items)
            log.info("${cart.items.size} cart items deleted")
        }

        cart.items.clear()
        log.info("Cart items cleared")
    }



    override fun getTotalPrice(cartId: Long): BigDecimal {
        val cart = getCart(cartId)
        cart.updateTotalAmount()
        return cart.totalAmount
    }

    @Transactional
    override fun initializeNewCart(): Long {
        val newCart = Cart()
        val savedCart = cartRepository.save(newCart)
        return savedCart.id ?: throw IllegalStateException("Failed to initialize new cart")
    }

    override fun getCartByUserId(userId: Long): Cart {
        return cartRepository.findByUserId(userId)
            .orElseThrow { CartNotFoundException("Please login or signup..") }
    }
}