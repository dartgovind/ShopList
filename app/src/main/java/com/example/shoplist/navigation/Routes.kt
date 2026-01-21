package com.example.shoplist.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes {
    @Serializable
    object SplashScreen: Routes()
    @Serializable
    object OnboardingPager: Routes()

    @Serializable
    object Login: Routes()

    @Serializable
    object Signup: Routes()

    @Serializable
    object Home: Routes()
}