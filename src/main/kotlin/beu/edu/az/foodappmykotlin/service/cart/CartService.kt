package beu.edu.az.foodappmykotlin.service.cart

import beu.edu.az.foodappmykotlin.entity.Cart
import beu.edu.az.foodappmykotlin.exception.CartNotFoundException
import beu.edu.az.foodappmykotlin.repository.CartItemRepository
import beu.edu.az.foodappmykotlin.repository.CartRepository
import lombok.RequiredArgsConstructor
import org.hibernate.query.sqm.tree.SqmNode.log
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional
import java.math.BigDecimal
import java.util.concurrent.atomic.AtomicLong

@Service
class CartService(private val cartRepository: CartRepository,
                  private val cartItemRepository: CartItemRepository): ICartService {

      //val cartIdGenerator = AtomicLong(0)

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

        val itemsToDelete = cart.items.toList()
        cart.items.clear()

        if (itemsToDelete.isNotEmpty()) {
            cartItemRepository.deleteAll(itemsToDelete)
            log.info("${itemsToDelete.size} cart items deleted")
        }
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

}