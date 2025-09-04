package com.example.demoapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.demoapp.presentation.animationAssignment.animation.AnimationScreen
import com.example.demoapp.presentation.animationAssignment.animation.AnimationViewModel
import com.example.demoapp.presentation.animationAssignment.onboarding.OnboardingScreen
import org.koin.java.KoinJavaComponent.get

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.ONBOARDING_SCREEN
    ) {

        composable(route = Routes.ANIMATION_SCREEN) {
            val viewModel: AnimationViewModel = get(AnimationViewModel::class.java)

            AnimationScreen(
                viewModel = viewModel
            ){ route ->
                navController.navigate(route)
            }
        }

        composable(route = Routes.ONBOARDING_SCREEN) {

            OnboardingScreen{ route ->
                navController.navigate(route)
            }
        }
    }
}