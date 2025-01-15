package beu.edu.az.foodappmykotlin.service.cart

import beu.edu.az.foodappmykotlin.auth.repository.UserRepository
import beu.edu.az.foodappmykotlin.entity.Cart
import beu.edu.az.foodappmykotlin.exception.CartNotFoundException
import beu.edu.az.foodappmykotlin.repository.CartRepository
import org.hibernate.query.sqm.tree.SqmNode.log
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal

@Service
class CartService(private val cartRepository: CartRepository,
                  private val userRepository: UserRepository): ICartService {

    override fun getCart(cartId: Long): Cart {
        val cart = cartRepository.getCartById(cartId)
            .orElseThrow { CartNotFoundException("Cart $cartId not found") }
        cart.updateTotalAmount()
        return cartRepository.save(cart)
    }

    @Transactional
    override fun clearCart(cartId: Long) {
        log.info("Clearing cart with ID: $cartId")

        val cart = cartRepository.findById(cartId)
            .orElseThrow { CartNotFoundException("Cart $cartId not found") }

        val user = cart.user
        if (user != null) {
            user.cart = null
            log.info("User ${user.id} cart reference set to null")
        }

        cartRepository.deleteById(cart.id!!)
        log.info("Cart deleted from db with ID: $cartId")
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
        return cartRepository.findCartByUserId(userId)
            .orElseGet {
                val user = userRepository.findById(userId)
                val newCart = Cart(user = user.get())
                cartRepository.save(newCart)
                newCart
            }
    }
}