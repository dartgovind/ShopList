package com.example.shoplist.presentation.auth.SignUp.Component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun NameField(name: MutableState<String>) {
    OutlinedTextField(
        value = name.value,
        onValueChange = { name.value=it },
        placeholder = { Text("Full name") },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        singleLine = true,
        colors = TextFieldDefaults.colors(
            focusedTextColor = Color.White,//When user is typing
            unfocusedTextColor = Color.Black,
            focusedContainerColor = Color.Black,
            unfocusedContainerColor = Color.White

        )
    )
}
