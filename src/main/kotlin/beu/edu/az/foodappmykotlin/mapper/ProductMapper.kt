package beu.edu.az.foodappmykotlin.mapper

import beu.edu.az.foodappmykotlin.dto.ProductDto
import beu.edu.az.foodappmykotlin.entity.Product
import beu.edu.az.foodappmykotlin.service.category.ICategoryService
import org.modelmapper.ModelMapper
import org.springframework.stereotype.Component

@Component
class ProductMapper(private val modelMapper: ModelMapper,
                    private val iCategoryService: ICategoryService) {

    fun toDto(product: Product): ProductDto {
        val productDto = modelMapper.map(product, ProductDto::class.java)
        val category = iCategoryService.getCategoryByName(product.category.name.toString())
        productDto.categoryName = category.name
        return productDto
    }

    fun toDtoList(products: MutableList<Product>): MutableList<ProductDto> {
        return products.map { toDto(it) }.toMutableList()
    }
}