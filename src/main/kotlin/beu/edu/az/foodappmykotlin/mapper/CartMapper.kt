package beu.edu.az.foodappmykotlin.mapper

import beu.edu.az.foodappmykotlin.dto.CartDto
import beu.edu.az.foodappmykotlin.entity.Cart
import org.modelmapper.ModelMapper
import org.springframework.stereotype.Component

@Component
class CartMapper(private val modelMapper: ModelMapper) {

    fun toDto(cart: Cart): CartDto {
        return modelMapper.map(cart, CartDto::class.java)
    }
}