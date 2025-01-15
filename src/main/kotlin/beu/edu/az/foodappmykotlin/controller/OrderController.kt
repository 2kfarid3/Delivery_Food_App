package beu.edu.az.foodappmykotlin.controller

import beu.edu.az.foodappmykotlin.exception.OrderNotFoundException
import beu.edu.az.foodappmykotlin.mapper.OrderMapper
import beu.edu.az.foodappmykotlin.model.response.ApiDataResponse
import beu.edu.az.foodappmykotlin.service.order.IOrderService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("api/v1/order")
class OrderController(private val orderService: IOrderService,
                      private val orderMapper: OrderMapper) {

    @PostMapping("/checkout")
    fun createOrder(@RequestParam userId: Long): ResponseEntity<ApiDataResponse> {
        return try {
            val order = orderService.placeOrder(userId)
            val orderDto = orderMapper.toDto(order)
            ResponseEntity.ok(ApiDataResponse("Success", orderDto))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiDataResponse("Error Occurred!", e.message))
        }
    }

    @GetMapping("/{orderId}/order")
    fun getOrderById(@PathVariable orderId: Long): ResponseEntity<ApiDataResponse> {
        return try {
            val order = orderService.getOrder(orderId)
            ResponseEntity.ok(ApiDataResponse("Success", order))
        } catch (e: OrderNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Oops!", e.message))
        }
    }

    @GetMapping("/{userId}/order")
    fun getUserOrders(@PathVariable userId: Long): ResponseEntity<ApiDataResponse> {
        return try {
            val orders = orderService.getUserOrders(userId)
            ResponseEntity.ok(ApiDataResponse("Success", orders))
        } catch (e: OrderNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Oops!", e.message))
        }
    }
}