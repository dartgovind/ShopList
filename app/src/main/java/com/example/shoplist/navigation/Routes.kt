package com.example.shoplist.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes {
    @Serializable
    object SplashScreen: Routes()
    @Serializable
    object Onboarding1: Routes()
    @Serializable
    object Onboarding2: Routes()
    @Serializable
    object Onboarding3: Routes()

    @Serializable
    object Login: Routes()

    @Serializable
    object Signup: Routes()

    @Serializable
    object Home: Routes()
}