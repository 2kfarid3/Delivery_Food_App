package beu.edu.az.foodappmykotlin.dto

import beu.edu.az.foodappmykotlin.entity.CartItem
import java.math.BigDecimal

data class CartDto(

    var totalAmount: BigDecimal = BigDecimal.ZERO,

    var items: MutableSet<CartItem> = mutableSetOf()
)
