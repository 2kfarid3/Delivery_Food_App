package beu.edu.az.foodappmykotlin.model.request

import beu.edu.az.foodappmykotlin.entity.Category

data class UpdateProductRequest(
    var name: String? = null,

    var star: Double = 5.0,

    var price: Double? = null,

    var quantity: Int = 1,

    var description: String? = null,

    var category: Category? = null,
)