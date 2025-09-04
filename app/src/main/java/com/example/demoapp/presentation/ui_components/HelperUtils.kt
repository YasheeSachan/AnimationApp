package com.example.demoapp.presentation.ui_components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.example.demoapp.data.remote.api.CardDataDto

/**
 * Creates an animated vertical gradient background for a given card.
 *
 * The gradient smoothly transitions between the card’s background color and end gradient
 * using a color animation. Darker shades are blended to give the background more depth.
 *
 * @param cardData The data model containing gradient colors.
 * @return A vertical [Brush] that animates when colors change.
 */
@Composable
fun animatedBackgroundGradient(cardData: CardDataDto): Brush {
    // Base and end colors parsed from hex strings provided in the card data
    val base = Color(android.graphics.Color.parseColor(cardData.backGroundColor))
    val end = Color(android.graphics.Color.parseColor(cardData.endGradient))

    // Animate base color transition
    val animatedBase by animateColorAsState(
        targetValue = base,
        animationSpec = tween(durationMillis = 800) // 0.8 second smooth animation
    )
    // Animate end color transition
    val animatedEnd by animateColorAsState(
        targetValue = end,
        animationSpec = tween(durationMillis = 800)
    )

    // Blend darker shades of base color for depth
    val topDark = animatedBase.mix(Color.Black, 0.75f) // 75% mix with black
    val midDark = animatedBase.mix(Color.Black, 0.58f) // 58% mix with black
    val bottom = animatedEnd.mix(animatedBase, 0.4f)   // Blend end with base

    // Construct a vertical gradient with custom color stops
    return Brush.verticalGradient(
        colorStops = arrayOf(
            0.0f to topDark,   // Top of gradient
            0.45f to midDark,  // Middle shade
            1.0f to bottom     // Bottom blend
        )
    )
}

/**
 * Blends two [Color] objects together.
 *
 * @param other The other color to blend with.
 * @param ratio The blending ratio (0 = this color, 1 = other color).
 * @return A new [Color] that is a mix of the two.
 */
fun Color.mix(other: Color, ratio: Float): Color {
    val t = ratio.coerceIn(0f, 1f) // Clamp ratio to [0,1]
    return Color(
        red * (1f - t) + other.red * t,
        green * (1f - t) + other.green * t,
        blue * (1f - t) + other.blue * t,
        alpha * (1f - t) + other.alpha * t
    )
}
