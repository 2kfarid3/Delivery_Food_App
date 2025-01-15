package beu.edu.az.foodappmykotlin.service.order

import beu.edu.az.foodappmykotlin.dto.OrderDto
import beu.edu.az.foodappmykotlin.entity.Order

interface IOrderService {
    fun placeOrder(userId: Long): Order
    fun getOrder(orderId: Long): Order
    fun getUserOrders(userId: Long): MutableList<Order>
}