package beu.edu.az.foodappmykotlin.auth.dto

data class RegisterRequest(
    val nameSurname: String = "",
    val username: String = "",
    val password: String = ""
)