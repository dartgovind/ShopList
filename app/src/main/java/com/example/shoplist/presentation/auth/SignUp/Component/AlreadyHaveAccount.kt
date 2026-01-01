package com.example.shoplist.presentation.auth.SignUp.Component

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.example.shoplist.ui.theme.BodyColor

@Composable
fun AlreadyHaveAccount(onClick:()-> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Text("Already have an account? ")
        Text(
            text = "Login",
            color = BodyColor,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.clickable { onClick()}
        )
    }
}