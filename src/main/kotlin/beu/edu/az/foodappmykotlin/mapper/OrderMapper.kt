package beu.edu.az.foodappmykotlin.mapper

import beu.edu.az.foodappmykotlin.dto.OrderDto
import beu.edu.az.foodappmykotlin.dto.OrderItemDto
import beu.edu.az.foodappmykotlin.entity.Order
import org.springframework.stereotype.Component

@Component
class OrderMapper(private val productMapper: ProductMapper) {

    fun toDto(order: Order): OrderDto {
        return OrderDto(
            totalAmount = order.totalAmount,
            status = order.orderStatus.name,
            orderDate = order.orderDate,
            items = order.orderItems.map { orderItem ->
            val product = orderItem.product
            OrderItemDto (
                price = orderItem.price,
                quantity = orderItem.quantity,
                productDto = productMapper.toDto(product)
            )
        }.toMutableList()
        )
    }

    fun toDtoList(orders: MutableList<Order>): MutableList<OrderDto> {
        return orders.map { toDto(it) }.toMutableList()
    }
}