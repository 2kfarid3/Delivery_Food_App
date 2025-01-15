package beu.edu.az.foodappmykotlin.service.cart

import beu.edu.az.foodappmykotlin.entity.Cart
import beu.edu.az.foodappmykotlin.entity.CartItem
import beu.edu.az.foodappmykotlin.exception.ProductNotFoundException
import beu.edu.az.foodappmykotlin.repository.CartItemRepository
import beu.edu.az.foodappmykotlin.repository.CartRepository
import beu.edu.az.foodappmykotlin.service.product.ProductService
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class CartItemService(private val cartItemRepository: CartItemRepository,
                      private val cartRepository: CartRepository,
                      private val productService: ProductService,
                      private val cartService: CartService): ICartItemService {

    private val logger = LoggerFactory.getLogger(CartItemService::class.java)

    override fun addItemToCart(userId: Long, productId: Long, quantity: Int): Cart {
        logger.info("Adding item to cart. User ID: $userId, Product ID: $productId, Quantity: $quantity")
        val cart = cartService.getCartByUserId(userId)
        val product = productService.getProductById(productId)

        val cartItem = cart.items
            .stream()
            .filter { cartItem -> cartItem.product?.id == product.id }
            .findFirst()
            .orElseGet {
                logger.info("Product not found in cart. Creating new cart item for Product ID: $productId")
                val newItem = CartItem()
                newItem.cart = cart
                newItem.product = product
                newItem.quantity = 0
                newItem.unitPrice = product.price!!
                newItem
            }

        cartItem.quantity += quantity
        cartItem.setTotalPrice()
        logger.debug("Updated cart item quantity: ${cartItem.quantity}, Total price: ${cartItem.totalPrice}")

        cart.addItem(cartItem)
        cartItemRepository.save(cartItem)
        logger.info("Cart updated successfully.")
        return cartRepository.save(cart)
    }

    override fun removeItemFromCart(cartId: Long, productId: Long): Cart {
        logger.info("Removing item from cart. Cart ID: $cartId, Product ID: $productId")
        val cart = cartService.getCart(cartId)
        val itemToRemove = getCartItem(cartId, productId)

        if (itemToRemove.quantity > 1) {
            itemToRemove.quantity -= 1
            itemToRemove.setTotalPrice()
            logger.debug("Decremented item quantity. New quantity: ${itemToRemove.quantity}")
        } else {
            cart.removeItem(itemToRemove)
            logger.info("Removed item from cart: Product ID: $productId")
        }
        return cartRepository.save(cart)
    }

    override fun removeCartItemDirectly(cartId: Long, productId: Long): Cart {
        logger.info("Removing cart item directly. Cart ID: $cartId, Product ID: $productId")
        val cart = cartService.getCart(cartId)
        val itemToRemove = getCartItem(cartId, productId)

        cart.removeItem(itemToRemove)
        logger.info("Item removed directly from cart: Product ID: $productId")
        return cartRepository.save(cart)
    }

    override fun getCartItem(cartId: Long, productId: Long): CartItem {
        val cart = cartService.getCart(cartId)
        val product = productService.getProductById(productId)
        return cart.items.stream()
            .filter { cartItem -> cartItem.product?.id == product.id }
            .findFirst().orElseThrow { ProductNotFoundException("Product not found") }
    }
}