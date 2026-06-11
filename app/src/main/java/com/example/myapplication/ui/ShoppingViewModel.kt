package com.example.myapplication.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.ShoppingDao
import com.example.myapplication.data.ShoppingItem
import com.example.myapplication.data.ThemePreferences
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ShoppingViewModel(
    private val shoppingDao: ShoppingDao,
    private val themePreferences: ThemePreferences
) : ViewModel() {

    val shoppingItems: StateFlow<List<ShoppingItem>> = shoppingDao.getAllItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val isDarkTheme: StateFlow<Boolean> = themePreferences.isDarkTheme
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), false)

    fun toggleTheme(isEnabled: Boolean) {
        viewModelScope.launch {
            themePreferences.setDarkTheme(isEnabled)
        }
    }

    fun addItem(name: String) {
        if (name.isBlank()) return
        viewModelScope.launch {
            shoppingDao.insertItem(ShoppingItem(name = name))
        }
    }

    fun toggleItemCheck(item: ShoppingItem) {
        viewModelScope.launch {
            shoppingDao.updateItem(item.copy(isChecked = !item.isChecked))
        }
    }

    fun deleteItem(item: ShoppingItem) {
        viewModelScope.launch {
            shoppingDao.deleteItem(item)
        }
    }
}