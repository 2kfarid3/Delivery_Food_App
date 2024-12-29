package beu.edu.az.foodappmykotlin.exception

data class ProductNotFoundException(override val message: String): RuntimeException()
