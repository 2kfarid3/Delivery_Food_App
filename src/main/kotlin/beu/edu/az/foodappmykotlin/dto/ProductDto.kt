package beu.edu.az.foodappmykotlin.dto

data class ProductDto(
    var name: String? = null,
    var star: Double = 5.0,
    var price: Double? = null,
    var quantity: Int = 1,
    var description: String? = null,
    var categoryName: String? = null
)
