package beu.edu.az.foodappmykotlin.controller

import beu.edu.az.foodappmykotlin.exception.ProductNotFoundException
import beu.edu.az.foodappmykotlin.mapper.ProductMapper
import beu.edu.az.foodappmykotlin.model.request.AddProductRequest
import beu.edu.az.foodappmykotlin.model.request.UpdateProductRequest
import beu.edu.az.foodappmykotlin.model.response.ApiDataResponse
import beu.edu.az.foodappmykotlin.service.product.IProductService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*


@RestController
@RequestMapping("api/v1/products")
class ProductController(private val iProductService: IProductService,
                        private val productMapper: ProductMapper) {

    @GetMapping("/all")
    fun getAllProducts(): ResponseEntity<ApiDataResponse> {
        try {
            val products = iProductService.getAllProducts()
            val convertedProducts = productMapper.toDtoList(products)

            return ResponseEntity.ok(ApiDataResponse("success", convertedProducts))
        } catch (e: Exception) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiDataResponse("Error: ", e.localizedMessage))
        }
    }

    @GetMapping("/product/{productId}/get")
    fun getProductById(@PathVariable productId: Long): ResponseEntity<ApiDataResponse> {
       return try {
            val product = iProductService.getProductById(productId)
            val convertedProduct = productMapper.toDto(product)

            ResponseEntity.ok(ApiDataResponse("success", convertedProduct))
        } catch (e: ProductNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Error: ", e.localizedMessage))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiDataResponse("Error: ", e.localizedMessage))
        }
    }

    @PostMapping("/add")
    fun addProduct(@RequestBody request: AddProductRequest): ResponseEntity<ApiDataResponse> {
        try {
            val product = iProductService.addProduct(request)
            return ResponseEntity.ok(ApiDataResponse("Product added!", product))
        } catch (e: Exception) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiDataResponse("Error: ", e.localizedMessage))
        }
    }

    @PutMapping("/product/{productId}/update")
    fun updateProduct(@PathVariable productId: Long,
                       @RequestBody request: UpdateProductRequest): ResponseEntity<ApiDataResponse> {
        return try {
            val product = iProductService.updateProduct(productId, request)
            ResponseEntity.ok(ApiDataResponse("Product updated", product))
        } catch (e: ProductNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Error: ", e.localizedMessage))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiDataResponse("Error: ", e.localizedMessage))
        }
    }

    @DeleteMapping("/product/{productId}/delete")
    fun deleteProduct(@PathVariable productId: Long): ResponseEntity<ApiDataResponse> {
        return try {
            val product = iProductService.deleteProductById(productId)
            ResponseEntity.ok(ApiDataResponse("Deleted!", product))
        } catch (e: ProductNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Error: ", e.localizedMessage))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiDataResponse("Error: ", e.localizedMessage))
        }
    }

    @GetMapping("/product/{name}/product-name")
    fun getProductsByName(@PathVariable name: String): ResponseEntity<ApiDataResponse> {
        return try {
            val products = iProductService.getProductsByName(name)
            val convertedProducts = productMapper.toDtoList(products)

            if (products.isEmpty()) {
                ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiDataResponse("No products found!: ", null))
            }

            ResponseEntity.ok(ApiDataResponse("Success!", convertedProducts))
        } catch (e: ProductNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Error: ", e.localizedMessage))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiDataResponse("Error: ", e.localizedMessage))
        }
    }

    @GetMapping("/product/{category}/product-category-name")
    fun getProductsByCategory(@PathVariable category: String): ResponseEntity<ApiDataResponse> {
        return try {
            val products = iProductService.getProductsByCategory(category)
            val convertedProducts = productMapper.toDtoList(products)

            if (products.isEmpty()) {
                ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiDataResponse("No products found!: ", convertedProducts))
            }

            ResponseEntity.ok(ApiDataResponse("Success!", products))
        } catch (e: ProductNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Error: ", e.localizedMessage))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiDataResponse("Error: ", e.localizedMessage))
        }
    }

    @GetMapping("/product/{category}/product-category-count")
    fun getCountProductsByCategory(@PathVariable category: String): ResponseEntity<ApiDataResponse> {
        return try {
            val products = iProductService.countProductsByCategory(category)
            ResponseEntity.ok(ApiDataResponse("Success!", products))
        } catch (e: ProductNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Error: ", e.localizedMessage))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiDataResponse("Error: ", e.localizedMessage))
        }
    }
}