package com.example.randomchoiceapplication.ViewModel

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.randomchoiceapplication.Model.Item
import kotlin.collections.mutableListOf

class MainActivityVM : ViewModel() {
    private val _items_list = mutableStateListOf<Item>()
    private var choosen_item_name = mutableStateOf("")
    fun get_item_name() : String {
        return choosen_item_name.value
    }

    val items: List<Item> get() = _items_list

    val item_count: Int get() = _items_list.size

    fun add_item(item_model: Item){
        _items_list.add(item_model)
        println(_items_list)
    }

    fun delete_element(deleted_name: String){
        // Поиск элемента с id равным переданному
        val indexToRemove = _items_list.indexOfFirst { it.name == deleted_name }

        // Если такой элемент найден (indexOfFirst возвращает -1, если не найден)
        if (indexToRemove != -1) {
            _items_list.removeAt(indexToRemove)
        }
    }

    fun choose_element(): Item? {
        if (_items_list.isNotEmpty()) {
            val element = _items_list.random()
            choosen_item_name.value = element.name
            return element
        }
        return null
    }
}