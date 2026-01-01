package com.example.shoplist.presentation.auth.SignUp.Screen

import android.R.attr.onClick
import android.R.attr.password
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.shoplist.navigation.Routes
import com.example.shoplist.presentation.auth.SignUp.Component.SignUpCard
import com.example.shoplist.presentation.auth.SignUp.Section.HeaderSection
import com.example.shoplist.presentation.auth.authViewModel.AuthViewModel
import com.example.shoplist.presentation.auth.userPreferanceViewModel.UserPreferencesViewModel
import com.example.shoplist.presentation.auth.util.ErrorDialog
import com.example.shoplist.presentation.auth.util.SuccessMessageBox
import com.example.shoplist.ui.theme.BodyColor
import com.example.shoplist.util.result.Result
import kotlinx.coroutines.delay
import kotlinx.coroutines.time.delay

@Composable
fun SignUpScreen(navHostController: NavHostController, authViewModel: AuthViewModel,userPreferencesViewModel: UserPreferencesViewModel) {
    val name = remember { mutableStateOf("") }
    val email = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }
    val State by authViewModel.authState.collectAsState()
    val isSuccess = State is Result.Success
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(BodyColor)
                    .blur(
                        radius = if(isSuccess) 6.dp else 0.dp
                    )
        ) {

            HeaderSection()

            SignUpCard(
                name,
                email,
                password,
                navHostController
                )
                {
                when {
                    name.value.isBlank()->{
                        authViewModel.setError("Please enter name")
                    }
                    email.value.isBlank() -> {
                        authViewModel.setError("Please enter email")
                    }
                    password.value.isBlank() -> {
                        authViewModel.setError("Please enter password")
                    }
                    else -> {
                        authViewModel.signup(
                            name=name.value,
                            email = email.value,
                            password = password.value
                        )
                    }
                }
            }
        }

        Box(
            modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center
        ) {

            when(val result=State){
                    is Result.Loading-> {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.3f)),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator()
                        }
                    }
                // ❌ Error
                is Result.Failure -> {
                    ErrorDialog(
                        message = result.message,
                        onDismiss = {
                            authViewModel.resetState()
                        }
                    )
                }
                is Result.Success->{
                    SuccessMessageBox("Account created successfully 🎉")
                    LaunchedEffect(Unit) {
                        userPreferencesViewModel.setFirstTimeLogin(false)
                        userPreferencesViewModel.setLoggedIn(true)
                        delay(1200)
                        navHostController.navigate(Routes.Home){
                            popUpTo(Routes.Signup){inclusive=true}
                        }
                        authViewModel.resetState()
                    }
                }
                else -> Unit
            }

        }
    }

}
















