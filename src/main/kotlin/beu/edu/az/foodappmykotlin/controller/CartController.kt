package beu.edu.az.foodappmykotlin.controller

import beu.edu.az.foodappmykotlin.entity.Cart
import beu.edu.az.foodappmykotlin.exception.CartNotFoundException
import beu.edu.az.foodappmykotlin.mapper.CartMapper
import beu.edu.az.foodappmykotlin.model.response.ApiDataResponse
import beu.edu.az.foodappmykotlin.service.cart.ICartService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("api/v1/cart")
class CartController(private val iCartService: ICartService,
                     private val cartMapper: CartMapper
) {

    @GetMapping("/getCart/{cartId}")
    fun getCart(@PathVariable cartId: Long): ResponseEntity<ApiDataResponse> {
        return try {
            val cart = iCartService.getCart(cartId)
            val mappedCart = cartMapper.toDto(cart)
            ResponseEntity.ok(ApiDataResponse("Success", mappedCart))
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
            iCartService.clearCart(cartId)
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
            val totalPrice = iCartService.getTotalPrice(cartId)
            ResponseEntity.ok(ApiDataResponse("Total price retrieved successfully", totalPrice))
        } catch (e: CartNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Cart not found", null))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiDataResponse("Error retrieving total price", null))
        }
    }

    @PostMapping("/initializeCart")
    fun initializeCart(): ResponseEntity<ApiDataResponse> {
        return try {
            val newCartId = iCartService.initializeNewCart()
            ResponseEntity.ok(ApiDataResponse("Cart initialized successfully", newCartId))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(ApiDataResponse("Error initializing cart", null))
        }
    }

    @GetMapping("/{userId}")
    fun getCartByUserId(@PathVariable userId: Long): ResponseEntity<Cart> {
        val cart = iCartService.getCartByUserId(userId)
        return ResponseEntity.ok(cart)
    }

}