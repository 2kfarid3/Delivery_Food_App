package beu.edu.az.foodappmykotlin.repository

import beu.edu.az.foodappmykotlin.entity.Cart
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.Optional

@Repository
interface CartRepository: JpaRepository<Cart, Long> {
    fun getCartById(id: Long): Optional<Cart>
    fun findCartByUserId(userId: Long): Optional<Cart>

}