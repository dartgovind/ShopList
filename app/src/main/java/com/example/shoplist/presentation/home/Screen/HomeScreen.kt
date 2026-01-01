package com.example.shoplist.presentation.home.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import com.example.shoplist.data.local.shoppingLists
import com.example.shoplist.presentation.home.Section.HeaderSection
import com.example.shoplist.presentation.home.Component.QuickActions
import com.example.shoplist.util.filter.getActiveLists



@Composable
fun HomeScreen(navHostController: NavHostController) {

    val activeLists = getActiveLists(shoppingLists)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF6F7F9))
    ) {
        HeaderSection(activeLists)

        QuickActions()

    }
}














