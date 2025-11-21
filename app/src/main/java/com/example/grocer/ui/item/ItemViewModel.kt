package com.example.grocer.ui.item

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.grocer.data.local.Category
import com.example.grocer.data.local.CategoryDao
import com.example.grocer.data.local.Item
import com.example.grocer.data.local.ItemDao
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ItemViewModel @Inject constructor(
    private val itemDao: ItemDao,
    private val categoryDao: CategoryDao,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val categoryId: Int = savedStateHandle.get<Int>("categoryId")!!

    val items: StateFlow<List<Item>> = itemDao.getItemsForCategory(categoryId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val category: StateFlow<Category?> = categoryDao.getCategory(categoryId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    fun addItem(name: String, quantity: Int, price: Double) {
        viewModelScope.launch {
            itemDao.insert(Item(name = name, categoryId = categoryId, quantity = quantity, price = price))
        }
    }

    fun deleteItem(item: Item) {
        viewModelScope.launch {
            itemDao.delete(item)
        }
    }
}
