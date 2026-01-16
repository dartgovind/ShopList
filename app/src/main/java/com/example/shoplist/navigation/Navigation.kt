package com.example.shoplist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.compose.runtime.getValue
import com.example.shoplist.presentation.auth.Login.Screen.LoginScreen
import com.example.shoplist.presentation.auth.SignUp.Screen.SignUpScreen
import com.example.shoplist.presentation.auth.authViewModel.AuthViewModel
import com.example.shoplist.presentation.auth.userPreferanceViewModel.UserPreferencesViewModel
import com.example.shoplist.presentation.home.Screen.HomeScreen
import com.example.shoplist.presentation.onboarding.Onboarding1
import com.example.shoplist.presentation.onboarding.Onboarding2
import com.example.shoplist.presentation.onboarding.Onboarding3
import com.example.shoplist.presentation.splash.SplashScreen

@Composable
fun Navigation(){
    val navHostController = rememberNavController()
    val authViewModel: AuthViewModel= hiltViewModel()
    val userPreferencesViewModel: UserPreferencesViewModel=hiltViewModel()
    val prefState by userPreferencesViewModel.state.collectAsState()
    NavHost(navController = navHostController, startDestination = Routes.SplashScreen) {
        composable<Routes.SplashScreen> {

            SplashScreen(
                navHostController = navHostController,
                isLoading = prefState.isLoading,
                onFinish = {

                    val destination = when {
                        prefState.isLoggedIn -> Routes.Home
                        prefState.isFirstTimeLogin -> Routes.Onboarding1
                        else -> Routes.Login
                    }

                    navHostController.navigate(destination) {
                        popUpTo(Routes.SplashScreen) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable <Routes.Onboarding1>{
            Onboarding1(navHostController)
        }
        composable <Routes.Onboarding2>{
            Onboarding2(navHostController)
        }
        composable <Routes.Onboarding3>{
            Onboarding3(navHostController)
        }
        composable <Routes.Login>{
            LoginScreen(navHostController,authViewModel,userPreferencesViewModel)
        }
        composable <Routes.Signup>{
            SignUpScreen(navHostController,authViewModel,userPreferencesViewModel)
        }
        composable <Routes.Home>{
            HomeScreen(navHostController)
        }
    }
}