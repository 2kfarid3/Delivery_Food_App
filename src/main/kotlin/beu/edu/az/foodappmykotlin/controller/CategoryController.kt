package beu.edu.az.foodappmykotlin.controller

import beu.edu.az.foodappmykotlin.entity.Category
import beu.edu.az.foodappmykotlin.exception.AlreadyExistsException
import beu.edu.az.foodappmykotlin.exception.CategoryNotFoundException
import beu.edu.az.foodappmykotlin.model.response.ApiDataResponse
import beu.edu.az.foodappmykotlin.service.category.ICategoryService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("api/v1/categories")
class CategoryController(private val iCategoryService: ICategoryService) {

    @GetMapping("/all")
    fun getAllCategories(): ResponseEntity<ApiDataResponse> {
        return try {
            val categories = iCategoryService.getAllCategories()
            ResponseEntity.ok(ApiDataResponse("Found!", categories))
        } catch (e: Exception) {
            ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(ApiDataResponse("Error", e.localizedMessage))
        }
    }

    @PostMapping("/add")
    fun addCategory(@RequestBody category: Category): ResponseEntity<ApiDataResponse> {
        return try {
            val addedCategory = iCategoryService.addCategory(category)
             ResponseEntity.ok(ApiDataResponse("Category added!", addedCategory))
        } catch (e: AlreadyExistsException) {
             ResponseEntity.status(HttpStatus.CONFLICT)
                 .body(ApiDataResponse("Error", e.localizedMessage))
        }
    }

    @GetMapping("/category/{id}")
    fun getCategory(@PathVariable id: Long): ResponseEntity<ApiDataResponse> {
        return try {
            val category = iCategoryService.getCategoryById(id)
            ResponseEntity.ok(ApiDataResponse("Category get!", category))
        } catch (e: CategoryNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(ApiDataResponse("Error", e.localizedMessage))
        }
    }

    @GetMapping("/category/{name}")
    fun getCategoryByName(@PathVariable name: String): ResponseEntity<ApiDataResponse> {
        return try {
            val category = iCategoryService.getCategoryByName(name)
            ResponseEntity.ok(ApiDataResponse("Category get!", category))
        } catch (e: CategoryNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(ApiDataResponse("Error", e.localizedMessage))
        }
    }

    @DeleteMapping("/category/{id}/delete")
    fun deleteCategory(@PathVariable id: Long): ResponseEntity<ApiDataResponse> {
        return try {
            val category = iCategoryService.deleteCategoryById(id)
            ResponseEntity.ok(ApiDataResponse("Category deleted!", category))
        } catch (e: CategoryNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Error", e.localizedMessage))
        }
    }

    @PutMapping("/category/{id}/update")
    fun updateCategory(@PathVariable id: Long, @RequestBody category: Category): ResponseEntity<ApiDataResponse> {
        return try {
            val updatedCategory = iCategoryService.updateCategory(id, category)
            ResponseEntity.ok(ApiDataResponse("Category updated!", updatedCategory))
        } catch (e: CategoryNotFoundException) {
            ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(ApiDataResponse("Error", e.localizedMessage))
        }
    }
}