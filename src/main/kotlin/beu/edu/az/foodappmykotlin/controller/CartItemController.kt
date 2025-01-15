package beu.edu.az.foodappmykotlin.controller

import beu.edu.az.foodappmykotlin.exception.CartNotFoundException
import beu.edu.az.foodappmykotlin.exception.ProductNotFoundException
import beu.edu.az.foodappmykotlin.mapper.CartMapper
import beu.edu.az.foodappmykotlin.model.response.ApiDataResponse
import beu.edu.az.foodappmykotlin.service.cart.CartItemService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("api/v1/cartItem")
class CartItemController(private val cartItemService: CartItemService,
                         private val cartMapper: CartMapper) {

    @PostMapping("/add")
    fun addItemToCart(
        @RequestParam userId: Long,
        @RequestParam productId: Long,
        @RequestParam quantity: Int
    ): ResponseEntity<ApiDataResponse> {
        return try {
            val updatedCart = cartItemService.addItemToCart(userId, productId, quantity)
            val mappedCart = cartMapper.toDto(updatedCart)
            ResponseEntity.ok(ApiDataResponse("Item added to cart", mappedCart))
        } catch (e: CartNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Please login or signup..", null))
        } catch (e: ProductNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Product not found", null))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiDataResponse("Error adding item to cart", null))
        }
    }

    @DeleteMapping("/remove")
    fun removeItemFromCart(
        @RequestParam cartId: Long,
        @RequestParam productId: Long
    ): ResponseEntity<ApiDataResponse> {
        return try {
            val updatedCart = cartItemService.removeItemFromCart(cartId, productId)
            ResponseEntity.ok(ApiDataResponse("Item removed from cart", updatedCart))
        } catch (e: CartNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Cart not found", null))
        } catch (e: ProductNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Product not found", null))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiDataResponse("Error removing item from cart", null))
        }
    }

    @DeleteMapping("/removeDirectly")
    fun removeCartItemDirectly(
        @RequestParam cartId: Long,
        @RequestParam productId: Long
    ): ResponseEntity<ApiDataResponse> {
        return try {
            cartItemService.removeCartItemDirectly(cartId, productId)
            ResponseEntity.ok(ApiDataResponse("Item removed directly from cart", null))
        } catch (e: CartNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Cart not found", null))
        } catch (e: ProductNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Product not found", null))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiDataResponse("Error directly removing item from cart", null))
        }
    }

    @GetMapping("/{cartId}/items/{productId}")
    fun getCartItem(@PathVariable cartId: Long, @PathVariable productId: Long): ResponseEntity<ApiDataResponse> {
        return try {
            val cartItem = cartItemService.getCartItem(cartId, productId)
            ResponseEntity.ok(ApiDataResponse("Success", cartItem))
        } catch (e: ProductNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Product not found", null))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiDataResponse("Error getting item", null))
        }
    }
}
