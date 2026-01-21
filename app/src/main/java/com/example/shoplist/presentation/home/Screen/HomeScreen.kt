package com.example.shoplist.presentation.home.Screen

import android.app.Activity
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBar
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.core.view.WindowCompat
import com.example.shoplist.data.local.shoppingLists
import com.example.shoplist.presentation.home.Component.QuickActions
import com.example.shoplist.presentation.home.Component.ShowRecentLists
import com.example.shoplist.presentation.home.Section.HeaderSection
import com.example.shoplist.ui.theme.BodyColor
import com.example.shoplist.ui.theme.backgroundColor
import com.example.shoplist.util.filter.getActiveLists

@Preview(showBackground = true)
@Composable
fun HomeScreen() {

    SetSystemBars()
    val activeLists = remember { getActiveLists(shoppingLists) }
    var selectedTab by remember { mutableStateOf(NavTab.HOME) }
    val listState = rememberLazyListState()

    // Chips tab dikhen jab header + quick actions nikal jaaye
    val showChips by remember {
        derivedStateOf {
            listState.firstVisibleItemIndex >= 2
        }
    }

    // Scroll direction se bottom bar hide/show
    val scrollOffset by remember {
        derivedStateOf {
            listState.firstVisibleItemScrollOffset +
                    (listState.firstVisibleItemIndex * 1000)
        }
    }

    var lastOffset by remember { mutableStateOf(0) }

    val showBottomBar by remember {
        derivedStateOf {
            val show = scrollOffset < lastOffset   // upar scroll = show
            lastOffset = scrollOffset
            show || scrollOffset < 40              // top par hamesha dikhe
        }
    }

    Scaffold(
        containerColor = backgroundColor,
        bottomBar = {
            AnimatedVisibility(
                visible = showBottomBar,
                enter = slideInVertically(tween(220)) { it },
                exit = slideOutVertically(tween(220)) { it }
            ) {
                BottomNavBar(
                    selectedTab = selectedTab,
                    onTabChange = { selectedTab = it }
                )
            }
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {

            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize()
            ) {
                item { HeaderSection(activeLists) }
                item { QuickActions() }
                item { ShowRecentLists() }
            }

            // Top fixed Search + Chips
            AnimatedVisibility(
                visible = showChips,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .zIndex(2f),
                enter = slideInVertically(tween(220)) { -it },
                exit = slideOutVertically(tween(220)) { -it }
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            BodyColor,
                            shape = RoundedCornerShape(bottomStart = 5.dp, bottomEnd = 5.dp)
                        )
                ) {
                    SearchBar(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 10.dp)
                    )

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState())
                            .padding(horizontal = 20.dp, vertical = 10.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        CategoryChip("Grocery")
                        CategoryChip("Fruits")
                        CategoryChip("Veg")
                        CategoryChip("Snacks")
                        CategoryChip("Dairy")
                    }
                }
            }
        }
    }
}



@Composable
fun SearchBar(
    modifier: Modifier = Modifier,
    hint: String = "Search products..."
) {
    Box(
        modifier = modifier
            .height(48.dp)
            .background(Color.White, RoundedCornerShape(14.dp))
            .padding(horizontal = 14.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                Icons.Default.Search,
                contentDescription = null,
                tint = Color.Gray
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = hint,
                color = Color.Gray,
                fontSize = 14.sp
            )
        }
    }
}

@Composable
fun CategoryChip(text: String) {
    Box(
        modifier = Modifier
            .background(
                Color.White,
                RoundedCornerShape(26.dp)
            )
            .padding(horizontal = 20.dp, vertical = 12.dp)
    ) {
        Text(
            text = text,
            fontSize = 15.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Black
        )
    }
}

@Composable
fun BottomNavBar(
    selectedTab: NavTab,
    onTabChange: (NavTab) -> Unit,
    modifier: Modifier = Modifier
) {
    BoxWithConstraints {
        val w = maxWidth

        val targetX = when (selectedTab) {
            NavTab.HOME -> -w * 0.36f
            NavTab.HISTORY -> -w * -0.13f
            NavTab.PROFILE -> w * 0.35f
            NavTab.ADD -> 0.dp
        }

        val animatedX by animateDpAsState(
            targetValue = targetX,
            animationSpec = tween(280, easing = FastOutSlowInEasing),
            label = ""
        )

        Box(
            modifier = modifier
                .fillMaxWidth()
                .height(118.dp)
                .background(Color.White)
        ) {

            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 32.dp, vertical = 9.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {

                if (selectedTab != NavTab.HOME) {
                    BottomItem(Icons.Default.Home, "Home", false) {
                        onTabChange(NavTab.HOME)
                    }
                } else Spacer(Modifier.width(48.dp))

                Spacer(Modifier.width(40.dp))

                if (selectedTab != NavTab.HISTORY) {
                    BottomItem(Icons.Default.History, "History", false) {
                        onTabChange(NavTab.HISTORY)
                    }
                } else Spacer(Modifier.width(48.dp))

                if (selectedTab != NavTab.PROFILE) {
                    BottomItem(Icons.Default.Person, "Profile", false) {
                        onTabChange(NavTab.PROFILE)
                    }
                } else Spacer(Modifier.width(48.dp))
            }

            Box(
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .offset(x=(-50).dp,y = (-12).dp)
            ) {
                BottomAddItem(
                    active = selectedTab == NavTab.ADD,
                    icon = Icons.Default.Add,
                    label = "Add",
                    onClick = { onTabChange(NavTab.ADD) }
                )
            }

            if (selectedTab != NavTab.ADD) {
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .offset(x = animatedX, y = (-12).dp)
                ) {
                    FloatingTabItem(tab = selectedTab)
                }
            }
        }
    }
}

@Composable
fun BottomItem(
    icon: ImageVector,
    label: String,
    active: Boolean,
    onClick: () -> Unit
) {
    val scale by animateFloatAsState(if (active) 1.1f else 1f, label = "")

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource()
                }
            ) { onClick() }
    ) {
        Icon(icon, null, tint = if (active) Color(0xFF00B26F) else Color.Gray, modifier = Modifier.size(22.dp))
        Text(label, fontSize = 14.sp, color = if (active) Color(0xFF00B26F) else Color.Gray)
    }
}

@Composable
fun BottomAddItem(
    active: Boolean,
    icon: ImageVector,
    label: String,
    onClick: () -> Unit
) {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.clickable(
        indication = null,
        interactionSource = remember { MutableInteractionSource() }
    ) { onClick() }) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .background(if (active) Color(0xFF00B26F) else Color(0xFFE8FFF3), RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = if (active) Color.White else Color(0xFF00B26F), modifier = Modifier.size(28.dp))
        }

        Spacer(Modifier.height(4.dp))
        Text(label, fontSize = 14.sp, color = if (active) Color(0xFF00B26F) else Color.Gray)
    }
}

@Composable
fun FloatingTabItem(tab: NavTab) {
    val (icon, label) = when (tab) {
        NavTab.HOME -> Icons.Default.Home to "Home"
        NavTab.HISTORY -> Icons.Default.History to "History"
        NavTab.PROFILE -> Icons.Default.Person to "Profile"
        NavTab.ADD -> Icons.Default.Add to "Add"
    }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(60.dp)
                .background(Color(0xFF00B26F), RoundedCornerShape(20.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = Color.White, modifier = Modifier.size(28.dp))
        }

        Spacer(Modifier.height(4.dp))
        Text(label, fontSize = 12.sp, color = Color(0xFF00B26F))
    }
}

@Composable
fun SetSystemBars() {
    val view = LocalView.current
    SideEffect {
        val window = (view.context as Activity).window

        // Status bar & navigation bar transparent
        window.statusBarColor = Color.Transparent.toArgb()
        window.navigationBarColor = Color.Transparent.toArgb()

        val controller = WindowCompat.getInsetsController(window, view)

        // 🔹 Status bar icons BLACK
        controller.isAppearanceLightStatusBars = true

        // 🔹 Navigation bar icons BLACK
        controller.isAppearanceLightNavigationBars = true
    }
}


enum class NavTab { HOME, ADD, HISTORY, PROFILE }


