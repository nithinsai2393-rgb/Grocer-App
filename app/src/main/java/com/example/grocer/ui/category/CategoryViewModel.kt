package com.example.grocer.ui.category

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.grocer.data.local.Category
import com.example.grocer.data.local.CategoryDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val categoryDao: CategoryDao
) : ViewModel() {

    val categories = categoryDao.getAllCategories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        viewModelScope.launch(Dispatchers.IO) {
            if (categoryDao.getAllCategories().first().isEmpty()) {
                addCategory("Vegetables", imageUri = "android.resource://com.example.grocer/drawable/groceries")
                addCategory("Dairy", imageUri = "android.resource://com.example.grocer/drawable/dairy")
                addCategory("Fruits", imageUri = "android.resource://com.example.grocer/drawable/fruits")
                addCategory("Backery", imageUri = "android.resource://com.example.grocer/drawable/bakery")
                addCategory("Meat", imageUri = "android.resource://com.example.grocer/drawable/meat")
                addCategory("Vegetarian", imageUri = "android.resource://com.example.grocer/drawable/vegetarian")
                addCategory("Beverages", imageUri = "android.resource://com.example.grocer/drawable/beverages")
                addCategory("Oats", imageUri = "android.resource://com.example.grocer/drawable/oats")
                addCategory("Snacks", imageUri = "android.resource://com.example.grocer/drawable/snacks")
                addCategory("Spices", imageUri = "android.resource://com.example.grocer/drawable/spices")
                addCategory("Sauce", imageUri = "android.resource://com.example.grocer/drawable/sauces")
                addCategory("Frozen Food", imageUri = "android.resource://com.example.grocer/drawable/frozenfood")
                addCategory("House & Cleaning", imageUri = "android.resource://com.example.grocer/drawable/houseandcleaning")
                addCategory("Personal Care", imageUri = "android.resource://com.example.grocer/drawable/personalcare")
                addCategory("Baby Care", imageUri = "android.resource://com.example.grocer/drawable/babycare")
                addCategory("Pet Care", imageUri = "android.resource://com.example.grocer/drawable/petcare")
            }
        }
    }

    private fun addCategory(name: String, imageUri: String? = null) {
        viewModelScope.launch(Dispatchers.IO) {
            categoryDao.insert(Category(name = name, imageUri = imageUri))
        }
    }
}
