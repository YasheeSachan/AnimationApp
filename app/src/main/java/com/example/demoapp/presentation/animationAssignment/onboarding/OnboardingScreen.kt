package com.example.demoapp.presentation.animationAssignment.onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import com.example.demoapp.navigation.Routes
import com.example.demoapp.ui.theme.DarkPurple
import com.example.demoapp.ui.theme.DemoAppTheme.fontSizes
import com.example.demoapp.ui.theme.Dimens
import com.example.demoapp.ui.theme.GoldenYellow
import com.example.demoapp.ui.theme.neoTypographyXXHDPI // 👈 choose based on density

/**
 * Composable function representing the Onboarding screen.
 *
 * - Displays a welcome message and app title.
 * - Provides navigation to the [AnimationScreen] when "Onboarding" text is clicked.
 *
 * @param navigate Lambda function to handle navigation to other screens.
 */
@Composable
fun OnboardingScreen(
    navigate: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkPurple),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "Welcome to",
                color = Color.White,
                style = MaterialTheme.typography.bodyMedium.copy(
                    fontSize = fontSizes.x_20_sp
                ),
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(Dimens.x_8_dp))
            Text(
                text = "Onboarding",
                color = GoldenYellow, // Yellow shade
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = fontSizes.x_2_0
                ),
                fontWeight = FontWeight.Bold,
                modifier = Modifier.clickable {
                    navigate(Routes.ANIMATION_SCREEN)
                }
            )
        }
    }
}
