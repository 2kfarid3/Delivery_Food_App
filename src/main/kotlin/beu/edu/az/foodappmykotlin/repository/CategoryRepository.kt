package beu.edu.az.foodappmykotlin.repository

import beu.edu.az.foodappmykotlin.entity.Category
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface CategoryRepository: JpaRepository<Category, Long> {

    fun findByName(name: String): Optional<Category>
}