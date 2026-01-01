package com.example.shoplist.presentation.auth.Login.Component

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

@Composable
fun EmailField(email: MutableState<String>) {
    OutlinedTextField(
        value = email.value,
        onValueChange = {email.value=it},
        placeholder = { Text("Email address") },
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        singleLine = true,
        colors = TextFieldDefaults.colors(
            focusedTextColor = Color.White,//When user is typing
            unfocusedTextColor = Color.Black,
            focusedContainerColor = Color.Black,
            unfocusedContainerColor = Color.White
        ),
        //--------Number KeyBoard------------
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email)
    )
}