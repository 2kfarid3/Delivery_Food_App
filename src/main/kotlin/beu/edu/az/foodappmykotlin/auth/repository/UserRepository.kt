package beu.edu.az.foodappmykotlin.auth.repository

import beu.edu.az.foodappmykotlin.auth.entity.User
import org.springframework.data.jpa.repository.JpaRepository
import java.util.*

interface UserRepository: JpaRepository<User, Long> {
    fun findByUsername(username: String): Optional<User>
}