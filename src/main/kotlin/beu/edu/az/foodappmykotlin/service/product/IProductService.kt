package beu.edu.az.foodappmykotlin.service.product

import beu.edu.az.foodappmykotlin.entity.Product
import beu.edu.az.foodappmykotlin.model.request.AddProductRequest
import beu.edu.az.foodappmykotlin.model.request.UpdateProductRequest

interface IProductService {
    fun addProduct(request: AddProductRequest): Product
    fun deleteProductById(id: Long)
    fun updateProduct(id: Long, request: UpdateProductRequest): Product
    fun getProductById(id: Long): Product
    fun getAllProducts(): MutableList<Product>
    fun getProductsByCategory(category: String): MutableList<Product>
    fun getProductsByName(name: String): MutableList<Product>
    fun countProductsByCategory(category: String): Long
}