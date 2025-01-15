package beu.edu.az.foodappmykotlin.dto

import java.math.BigDecimal

data class CartItemDto(

    var quantity: Int = 0,

    var unitPrice: BigDecimal = BigDecimal.ZERO,

    var productDto: ProductDto = ProductDto()
)