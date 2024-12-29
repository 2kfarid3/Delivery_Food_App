package beu.edu.az.foodappmykotlin.service.category

import beu.edu.az.foodappmykotlin.entity.Category

interface ICategoryService {
    fun getCategoryById(id: Long): Category
    fun getCategoryByName(name: String): Category
    fun getAllCategories(): MutableList<Category>
    fun addCategory(category: Category): Category
    fun updateCategory(id: Long, category: Category): Category
    fun deleteCategoryById(id: Long)
}