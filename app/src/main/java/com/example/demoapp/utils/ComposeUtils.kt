package com.example.demoapp.utils

import androidx.compose.animation.core.Animatable
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
import androidx.compose.ui.graphics.graphicsLayer

/**
 * A custom Modifier that adds a "bounce" click animation effect.
 * When pressed, the view scales down slightly and then scales back up when released.
 *
 * @param onClick The action to perform when the button is clicked.
 * @return The modified [Modifier] with a bouncing effect on click.
 */
fun Modifier.bounceClick(
    onClick: () -> Unit
) = composed {

    // Used to track interaction events such as button press
    val interactionSource = remember { MutableInteractionSource() }

    // Observes whether the button is currently being pressed
    val pressed by interactionSource.collectIsPressedAsState()

    // Scale factor when the button is pressed
    val scaleDown = 0.9f

    // Animatable object to smoothly transition between scales
    val animatable = remember {
        Animatable(1f)
    }

    LaunchedEffect(key1 = pressed) {
        if (pressed) {
            animatable.animateTo(scaleDown)
        } else {
            animatable.animateTo(1f)
        }
    }

    // Applies scaling transformation based on the animation value
    graphicsLayer {
        val scale = animatable.value
        scaleX = scale
        scaleY = scale
    }.clickable(
        interactionSource = interactionSource,
        indication = null
    ) {
        onClick()
    }
}