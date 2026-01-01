package com.example.shoplist.presentation.auth.Login.Screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.shoplist.navigation.Routes
import com.example.shoplist.presentation.auth.Login.Component.EmailField
import com.example.shoplist.presentation.auth.Login.Component.GoogleButton
import com.example.shoplist.presentation.auth.Login.Component.OrDivider
import com.example.shoplist.presentation.auth.Login.Component.PasswordField
import com.example.shoplist.presentation.auth.Login.Component.SecurityNote
import com.example.shoplist.presentation.auth.Login.Component.SignInButton
import com.example.shoplist.presentation.auth.Login.Component.SignUpText
import com.example.shoplist.presentation.auth.Login.Component.WelcomeText
import com.example.shoplist.presentation.auth.Login.Section.LogoSection
import com.example.shoplist.presentation.auth.authViewModel.AuthViewModel
import com.example.shoplist.presentation.auth.userPreferanceViewModel.UserPreferencesViewModel
import com.example.shoplist.presentation.auth.util.ErrorDialog
import com.example.shoplist.presentation.auth.util.SuccessMessageBox
import com.example.shoplist.util.result.Result
import kotlinx.coroutines.delay
import androidx.compose.ui.draw.blur


@Composable
fun LoginScreen(
    navHostController: NavHostController,
    authViewModel: AuthViewModel,
    userPreferencesViewModel: UserPreferencesViewModel
) {

    val state by authViewModel.authState.collectAsState()
    val isSuccess = state is Result.Success
    val email = remember { mutableStateOf("") }
    val password = remember { mutableStateOf("") }

    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        // --------Main Screen--------
        Column(
            modifier = Modifier.blur(
                radius = if(isSuccess) 6.dp else 0.dp
            )
        ){
            ScreenParts(
                email = email,
                password = password,
                navHostController,

                ){
                when {
                    email.value.isBlank() -> {
                        authViewModel.setError("Please enter email")
                    }
                    password.value.isBlank() -> {
                        authViewModel.setError("Please enter password")
                    }
                    else -> {
                        authViewModel.login(
                            email = email.value,
                            password = password.value
                        )
                    }
                }
            }
        }



        // 🔹 Overlay for Loading / Error
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            when (val result = state) {

                // ⏳ Loading
                is Result.Loading -> {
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

                // ✅ Success
                is Result.Success -> {

                    SuccessMessageBox("Welcome back 👏🏻")
                    LaunchedEffect(Unit) {
                        userPreferencesViewModel.setLoggedIn(true)

                        delay(1200)

                        navHostController.navigate(Routes.Home) {
                            popUpTo(Routes.Login) { inclusive = true }
                        }

                        authViewModel.resetState()
                    }
                }

                else -> Unit
            }
        }
    }
}



@Composable
fun ScreenParts(email: MutableState<String>,password: MutableState<String>,navHostController: NavHostController, onClick:()->Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Spacer(modifier = Modifier.height(40.dp))

        LogoSection()

        Spacer(modifier = Modifier.height(24.dp))

        WelcomeText()

        Spacer(modifier = Modifier.height(30.dp))

        GoogleButton()

        Spacer(modifier = Modifier.height(20.dp))

        OrDivider()

        Spacer(modifier = Modifier.height(20.dp))

        EmailField(email)

        Spacer(modifier = Modifier.height(16.dp))

        PasswordField(password)

        Spacer(modifier = Modifier.height(24.dp))

        SignInButton(onClick)

        Spacer(modifier = Modifier.height(20.dp))

        SignUpText({
        navHostController.navigate(Routes.Signup){
            popUpTo(Routes.Login) { inclusive = true }
        }
        })

        Spacer(modifier = Modifier.weight(1f))

        SecurityNote()

        Spacer(modifier = Modifier.height(20.dp))
    }
}














