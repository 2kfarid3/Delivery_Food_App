package beu.edu.az.foodappmykotlin.repository

import beu.edu.az.foodappmykotlin.entity.Order
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface OrderRepository: JpaRepository<Order, Long> {
    fun findByUserId(userId: Long): MutableList<Order>
}