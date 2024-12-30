package beu.edu.az.foodappmykotlin.model.request

import java.math.BigDecimal

data class AddProductRequest(
    var name: String? = null,

    var star: Double = 5.0,

    var price: BigDecimal? = null,

    var quantity: Int = 1,

    var description: String? = null,

    var category: String
)
