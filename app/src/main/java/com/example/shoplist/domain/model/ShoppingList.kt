package com.example.shoplist.domain.model

data class ShoppingList(
    val title: String,
    val date: String,
    val items: List<ShoppingItem>
)