package beu.edu.az.foodappmykotlin.auth.dto

data class UserResponse(
    val token: String = "",
    val success: Boolean = false,
    val statusCode: Int = 0
)