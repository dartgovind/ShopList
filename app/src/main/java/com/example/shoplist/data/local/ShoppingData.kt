package com.example.shoplist.data.local

import com.example.shoplist.domain.model.ShoppingItem
import com.example.shoplist.domain.model.ShoppingList


val shoppingLists = listOf(
    ShoppingList(
        title = "Weekly Groceries",
        date = "Today, Jan 15",
        items = listOf(
            ShoppingItem("Milk", true),
            ShoppingItem("Eggs", false),
            ShoppingItem("Bread", true),
            ShoppingItem("Rice", true)
        )
    ),
    ShoppingList(
        title = "Office Snacks",
        date = "Jan 14",
        items = listOf(
            ShoppingItem("Chips", true),
            ShoppingItem("Juice", false)
        )
    )
)
