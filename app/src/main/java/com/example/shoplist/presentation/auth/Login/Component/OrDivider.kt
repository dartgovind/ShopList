package com.example.shoplist.presentation.auth.Login.Component

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp

@Composable
fun OrDivider() {
    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Divider(modifier = Modifier.weight(1f))
        Text(
            text = "  OR  ",
            fontSize = 14.sp,
            color = Color.Gray
        )
        Divider(modifier = Modifier.weight(1f))
    }
}