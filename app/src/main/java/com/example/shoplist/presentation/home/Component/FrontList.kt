package com.example.shoplist.presentation.home.Component

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.shoplist.domain.model.ShoppingList

@OptIn(ExperimentalFoundationApi::class)
@Composable//               List of Shopping List
fun FrontList(lists: List<ShoppingList>) {

    val pagerState = rememberPagerState { lists.size }

    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 8.dp),
        pageSpacing = 16.dp
    ) { page ->

        val list = lists[page]

        ListDetail(list)
    }
}
