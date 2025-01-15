package beu.edu.az.foodappmykotlin.dto

data class UserDto(

    var nameSurname: String = "",

    var username: String = "",

    var password: String = "",

    var cart: CartDto? = null,

    var orders: MutableList<OrderDto>? = null
)