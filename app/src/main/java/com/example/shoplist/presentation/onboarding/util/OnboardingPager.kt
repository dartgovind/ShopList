package com.example.shoplist.presentation.onboarding.util

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.shoplist.navigation.Routes
import com.example.shoplist.presentation.onboarding.Onboarding1
import com.example.shoplist.presentation.onboarding.Onboarding2
import com.example.shoplist.presentation.onboarding.Onboarding3
import kotlinx.coroutines.launch


@Composable
fun OnboardingPager(navHostController: NavHostController) {
    val pagerState = rememberPagerState(pageCount = { 3 })
    val scope = rememberCoroutineScope()

    HorizontalPager(
        state = pagerState,
        modifier = Modifier.fillMaxSize()
    ) { page ->
        when (page) {
            0 -> Onboarding1(
                onNext = {
                    scope.launch {
                        pagerState.animateScrollToPage(1)
                    }
                },
                onSkip = { navHostController.navigate(Routes.Login) }
            )

            1 -> Onboarding2(
                onNext = {
                    scope.launch {
                        pagerState.animateScrollToPage(2)
                    }
                },
                onSkip = { navHostController.navigate(Routes.Login) }
            )

            2 -> Onboarding3(
                onFinish = {
                    navHostController.navigate(Routes.Login) {
                        popUpTo(Routes.OnboardingPager) { inclusive = true }
                    }
                },
                onSkip = { navHostController.navigate(Routes.Login) }
            )
        }
    }
}

