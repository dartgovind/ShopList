package com.example.shoplist.presentation.auth.SignUp.Component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.shoplist.navigation.Routes
import com.example.shoplist.presentation.auth.Login.Component.EmailField
import com.example.shoplist.presentation.auth.Login.Component.PasswordField

@Composable
fun SignUpCard(
    name: MutableState<String>,
    email: MutableState<String>,
    password: MutableState<String>,
    navHostController: NavHostController,
    onClick:()->Unit
    ) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(450.dp)
            .offset(y = (-32).dp)
            .background(
                Color.White,
                RoundedCornerShape(32.dp, topEnd = 0.dp, bottomEnd = 32.dp)
            )
            .padding(horizontal = 24.dp, vertical = 32.dp)
    ) {

        NameField(name)
        Spacer(modifier = Modifier.height(18.dp))

        EmailField(email)
        Spacer(modifier = Modifier.height(18.dp))

        PasswordField(password)
        Spacer(modifier = Modifier.height(70.dp))

        SignUpButton(onClick)
        Spacer(modifier = Modifier.height(20.dp))

        AlreadyHaveAccount({
            navHostController.navigate(Routes.Login){
                popUpTo(Routes.Signup) { inclusive = true }
            }
        })
    }
}