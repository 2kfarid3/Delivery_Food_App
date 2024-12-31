package beu.edu.az.foodappmykotlin.repository

import beu.edu.az.foodappmykotlin.entity.CartItem
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface CartItemRepository: JpaRepository<CartItem, Long> {
    fun deleteAllByCartId(id: Long)
}