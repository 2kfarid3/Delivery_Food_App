package beu.edu.az.foodappmykotlin.auth.dto

data class LoginRequest(
    val username: String = "",
    val password: String = ""
)