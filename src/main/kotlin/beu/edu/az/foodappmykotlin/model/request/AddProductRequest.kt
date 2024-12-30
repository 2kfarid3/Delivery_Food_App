package beu.edu.az.foodappmykotlin.model.request

data class AddProductRequest(
    var name: String? = null,

    var star: Double = 5.0,

    var price: Double? = null,

    var quantity: Int = 1,

    var description: String? = null,

    var category: String
)
