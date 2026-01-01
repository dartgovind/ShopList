package com.example.shoplist.presentation.onboarding.util

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.shoplist.navigation.Routes
import com.example.shoplist.ui.theme.BodyColor
import com.example.shoplist.ui.theme.Gray
import com.example.shoplist.ui.theme.LightGreen


//---------------Skip-----------------------
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Top(navHostController: NavHostController) {

    TopAppBar(
        modifier = Modifier.fillMaxWidth(),
        title = {},
        actions = {
            Text(
                text = "Skip",
                fontWeight = FontWeight.Medium,
                fontSize = 22.sp,
                color = Gray,
                modifier = Modifier
                    .padding(end = 20.dp) // 👈 sirf content padding
                    .clickable {
                        navHostController.navigate(Routes.Login)
                    }
            )
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color.White
        )
    )
}


//-------------TickBox----------------------
@Composable
fun BoxMain(icon: ImageVector) {
    Box(
        modifier = Modifier
            .shadow(
                elevation = 14.dp,
                shape = RoundedCornerShape(20.dp),
                ambientColor = Color.Black.copy(alpha = 0.12f),
                spotColor = Color.Black.copy(alpha = 0.12f)
            )
            .size(240.dp)
            .background(color = LightGreen, shape = RoundedCornerShape(20)),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = "Shopping Cart",
            tint = BodyColor,
            modifier = Modifier.size(90.dp)
        )
    }
}

//-----------Bottom Button---------------------
@Composable
fun Bottom(
    text: String,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .height(60.dp)
            .fillMaxWidth()
            .padding(horizontal = 30.dp)
            .background(color = BodyColor, shape = RoundedCornerShape(20.dp))
            .clickable {
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {
        Text(text, fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color.White)
    }
}