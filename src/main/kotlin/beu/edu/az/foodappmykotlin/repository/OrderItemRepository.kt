package beu.edu.az.foodappmykotlin.repository

import beu.edu.az.foodappmykotlin.entity.OrderItem
import org.springframework.data.jpa.repository.JpaRepository

interface OrderItemRepository: JpaRepository<OrderItem, Long> {
}