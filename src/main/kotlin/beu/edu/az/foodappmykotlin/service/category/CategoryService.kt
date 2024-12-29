package beu.edu.az.foodappmykotlin.service.category

import beu.edu.az.foodappmykotlin.entity.Category
import beu.edu.az.foodappmykotlin.exception.AlreadyExistsException
import beu.edu.az.foodappmykotlin.exception.CategoryNotFoundException
import beu.edu.az.foodappmykotlin.repository.CategoryRepository
import org.springframework.stereotype.Service
import java.util.*

@Service
class CategoryService(private val categoryRepository: CategoryRepository): ICategoryService {

    override fun getCategoryById(id: Long): Category {
        return categoryRepository.findById(id)
            .orElseThrow { CategoryNotFoundException("Category not found with id : $id") }
    }

    override fun getCategoryByName(name: String): Category {
        return categoryRepository.findByName(name)
            .orElseThrow { CategoryNotFoundException("Category not found with name : $name") }
    }

    override fun getAllCategories(): MutableList<Category> {
        return categoryRepository.findAll()
    }

    override fun addCategory(category: Category): Category {
        return Optional.of(category).filter { categoryFilter ->
            !categoryRepository.existsById(categoryFilter.id!!)
        }
            .map(categoryRepository::save)
            .orElseThrow { AlreadyExistsException("Category already exists with id : ${category.id}") }
    }

    override fun updateCategory(id: Long, category: Category): Category {
        return categoryRepository.findById(id)
            .map { existingCategory ->
                existingCategory.name = category.name
                categoryRepository.save(existingCategory)
            }
            .orElseThrow { CategoryNotFoundException("Category not found with id : $id") }
    }

    override fun deleteCategoryById(id: Long) {
        return categoryRepository.findById(id)
            .map(categoryRepository :: delete)
            .orElseThrow { CategoryNotFoundException("Category not found with id : $id") }
    }
}