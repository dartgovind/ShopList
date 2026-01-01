package com.example.shoplist.presentation.auth.Login.Component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.example.shoplist.ui.theme.BodyColor

@Composable
fun SignUpText(onClick:()->Unit) {
    Row {
        Text("Don't have an account? ")
        Text(
            text = "Sign Up",
            color = BodyColor,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.clickable {
                onClick()
            }
        )
    }
}