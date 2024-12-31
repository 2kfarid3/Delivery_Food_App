package beu.edu.az.foodappmykotlin.repository

import beu.edu.az.foodappmykotlin.entity.Product
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface ProductRepository: JpaRepository<Product, Long> {

    fun findByCategoryName(category: String): MutableList<Product>

    fun countProductsByCategoryName(category: String): Long

    fun findProductsByName(name: String): MutableList<Product>
}