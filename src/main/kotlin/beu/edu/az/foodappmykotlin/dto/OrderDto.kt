package beu.edu.az.foodappmykotlin.dto

import java.math.BigDecimal
import java.time.LocalDateTime

data class OrderDto(
    val totalAmount: BigDecimal = BigDecimal.ZERO,
    val status: String = "",
    val orderDate: LocalDateTime = LocalDateTime.now(),
    val items: MutableList<OrderItemDto> = mutableListOf()
)
