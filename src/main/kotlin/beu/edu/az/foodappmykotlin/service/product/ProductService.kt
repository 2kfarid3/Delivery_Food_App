package beu.edu.az.foodappmykotlin.service.product

import beu.edu.az.foodappmykotlin.entity.Category
import beu.edu.az.foodappmykotlin.entity.Product
import beu.edu.az.foodappmykotlin.exception.CategoryNotFoundException
import beu.edu.az.foodappmykotlin.exception.ProductNotFoundException
import beu.edu.az.foodappmykotlin.model.request.AddProductRequest
import beu.edu.az.foodappmykotlin.model.request.UpdateProductRequest
import beu.edu.az.foodappmykotlin.repository.CategoryRepository
import beu.edu.az.foodappmykotlin.repository.ProductRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class ProductService(private val productRepository: ProductRepository,
                     private val categoryRepository: CategoryRepository): IProductService {

    private val logger = LoggerFactory.getLogger(ProductService::class.java)

    override fun addProduct(request: AddProductRequest): Product {
        logger.info("Adding product: ${request.name}")
        val categoryName = request.category

        val category = categoryRepository.findByName(categoryName)
            .orElseGet {
                logger.info("Category not found: $categoryName. Creating new category.")
                val newCategory = Category(name = categoryName)
                categoryRepository.save(newCategory)
            }

        val product = createProduct(request, category)
        logger.info("Saving product: ${product.name}")
        return productRepository.save(product)
    }

    private fun createProduct(request: AddProductRequest, category: Category): Product {
        logger.debug("Creating product with name: ${request.name}, category: ${category.name}")
        return Product(
            name = request.name,
            star = request.star,
            price = request.price,
            quantity = request.quantity,
            description = request.description,
            category = category
        )
    }

    override fun deleteProductById(id: Long) {
        productRepository.findById(id)
            .ifPresentOrElse(
                productRepository::delete
            ) { throw ProductNotFoundException("Product not found with id: $id") }
    }


    override fun updateProduct(id: Long, request: UpdateProductRequest): Product {
        return productRepository.findById(id)
            .map { existingProduct ->
                existingProduct.apply {
                    updateExistingProduct(request, existingProduct)
                }
            }
            .map(productRepository :: save)
            .orElseThrow { ProductNotFoundException("Product not found with id: $id") }
    }

    private fun updateExistingProduct(request: UpdateProductRequest, existingProduct: Product): Product {
        existingProduct.name = request.name
        existingProduct.star = request.star
        existingProduct.price = request.price
        existingProduct.quantity = request.quantity
        existingProduct.description = request.description

        val category = categoryRepository.findByName(request.category?.name.toString())
        if (!category.isPresent) {
            throw CategoryNotFoundException("Category not found with name: ${request.category?.name.toString()}")
        }
        existingProduct.category = category.get()
        return existingProduct
    }

    override fun getAllProducts(): MutableList<Product> {
        return productRepository.findAll()
    }

    override fun getProductById(id: Long): Product {
        return productRepository.findById(id)
            .orElseThrow { ProductNotFoundException("Product not found with id: $id") }
    }

    override fun getProductsByCategory(category: String): MutableList<Product> {
        return productRepository.findByCategoryName(category)
    }

    override fun getProductsByName(name: String): MutableList<Product> {
        return productRepository.findProductsByName(name)
    }

    override fun countProductsByCategory(category: String): Long {
        return productRepository.countProductsByCategoryName(category) + 1
    }
}