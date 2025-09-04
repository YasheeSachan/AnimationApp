package com.example.demoapp.presentation.animationAssignment.animation

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import com.example.demoapp.navigation.Routes
import com.example.demoapp.presentation.ui_components.ExpandableCardSequential
import com.example.demoapp.presentation.ui_components.animatedBackgroundGradient
import com.example.demoapp.ui.theme.*

@Composable
fun AnimationScreen(
    viewModel: AnimationViewModel,
    navigate: (String) -> Unit
) {
    // Track how many cards are visible on the screen
    var visibleCardsCount by remember { mutableStateOf(1) }

    // Track which card is currently expanded
    var expandedIndex by remember { mutableStateOf(0) }

    // Extract background color for the currently expanded card, or fallback to a default
    val expandedBaseColor = viewModel.state.cards?.getOrNull(expandedIndex)?.backGroundColor?.let {
        Color(android.graphics.Color.parseColor(it))
    } ?: DarkGrayDefault

    // Create animated gradient background based on current card, or fallback to DarkPurple
    val backgroundGradient =
        viewModel.state.cards?.getOrNull(expandedIndex)?.let { animatedBackgroundGradient(it) }
            ?: SolidColor(DarkPurple)

    // Root container for the screen
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(brush = backgroundGradient)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(Dimens.x_16_dp),
            verticalArrangement = Arrangement.spacedBy(Dimens.x_12_dp)
        ) {
            // ---------- Top App Bar ----------
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = {
                    // Navigate back to onboarding screen
                    navigate(Routes.ONBOARDING_SCREEN)
                }) {
                    Icon(
                        imageVector = Icons.Default.ArrowBack,
                        contentDescription = "Back",
                        tint = PureWhite
                    )
                }

                Text(
                    text = "Onboarding",
                    color = PureWhite,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.height(Dimens.x_16_dp))

            // ---------- Expandable Cards ----------
            // Show cards progressively based on user interaction
            viewModel.state.cards?.take(visibleCardsCount)?.forEachIndexed { index, card ->
                AnimatedVisibility(
                    visible = true,
                    enter = slideInVertically(
                        initialOffsetY = { it }, // Slide from bottom
                        animationSpec = tween(600)
                    ) + fadeIn(),
                    exit = ExitTransition.None
                ) {
                    ExpandableCardSequential(
                        cardData = card,
                        isExpanded = index == expandedIndex,
                        index = index,
                        expandedBaseColor = expandedBaseColor,
                        onCardClick = {
                            if (index == expandedIndex) {
                                // Case 1: Clicked the already expanded card
                                if (visibleCardsCount < viewModel.state.cards?.size!!) {
                                    // Reveal next card and expand it
                                    visibleCardsCount++
                                    expandedIndex = visibleCardsCount - 1
                                } else {
                                    // No more cards left → collapse
                                    expandedIndex = -1
                                }
                            } else {
                                // Case 2: Expand a new card when clicked
                                expandedIndex = index
                            }
                        }
                    )
                }
            }
        }
    }
}
