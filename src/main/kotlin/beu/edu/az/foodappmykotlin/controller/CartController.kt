package beu.edu.az.foodappmykotlin.controller

import beu.edu.az.foodappmykotlin.exception.CartNotFoundException
import beu.edu.az.foodappmykotlin.model.response.ApiDataResponse
import beu.edu.az.foodappmykotlin.service.cart.CartService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("api/v1/cart")
class CartController(private val cartService: CartService) {

    @GetMapping("/getCart/{cartId}")
    fun getCart(@PathVariable cartId: Long): ResponseEntity<ApiDataResponse> {
        return try {
            val cart = cartService.getCart(cartId)
            ResponseEntity.ok(ApiDataResponse("Success", cart))
        } catch (e: CartNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Cart not found", null))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiDataResponse("Error clearing cart", null))
        }
    }

    @DeleteMapping("/clear/{cartId}")
    fun clearCart(@PathVariable cartId: Long): ResponseEntity<ApiDataResponse> {
        return try {
            cartService.clearCart(cartId)
            ResponseEntity.ok(ApiDataResponse("Cart cleared successfully", null))
        } catch (e: CartNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Cart not found", null))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiDataResponse("Error clearing cart", null))
        }
    }

    @GetMapping("/totalPrice/{cartId}")
    fun getTotalPrice(@PathVariable cartId: Long): ResponseEntity<ApiDataResponse> {
        return try {
            val totalPrice = cartService.getTotalPrice(cartId)
            ResponseEntity.ok(ApiDataResponse("Total price retrieved successfully", totalPrice))
        } catch (e: CartNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Cart not found", null))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiDataResponse("Error retrieving total price", null))
        }
    }
}