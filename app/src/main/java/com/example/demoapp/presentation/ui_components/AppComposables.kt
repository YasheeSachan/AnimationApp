package com.example.demoapp.presentation.ui_components

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import coil.compose.AsyncImage
import com.example.demoapp.data.remote.api.CardDataDto
import com.example.demoapp.ui.theme.DemoAppTheme.dimens

/**
 * A composable card that can toggle between **collapsed** and **expanded** states
 * as part of a sequential animation flow.
 *
 * - Collapsed state: Shows a small row with an image, title, and dropdown icon.
 * - Expanded state: Shows a full card with an image and description text.
 *
 * @param cardData The data model for the card (title, image, colors, text).
 * @param isExpanded Whether the card is currently expanded.
 * @param index Position of the card in the list (used for staggered offset/rotation).
 * @param expandedBaseColor The base color applied when the card is expanded.
 * @param onCardClick Callback triggered when the card is clicked.
 */
@Composable
fun ExpandableCardSequential(
    cardData: CardDataDto,
    isExpanded: Boolean,
    index: Int,
    expandedBaseColor: Color,
    onCardClick: () -> Unit
) {
    // Background color depends on state
    val bgColor = if (isExpanded) {
        Color(android.graphics.Color.parseColor(cardData.backGroundColor))
    } else {
        expandedBaseColor.copy(alpha = 0.6f)
    }

    // Slight rotation for collapsed cards → alternating tilt left/right
    val rotation = if (!isExpanded) {
        if (index % 2 == 0) -3f else 3f
    } else 0f

    // Vertical offset for collapsed cards to create stacked look
    var translationY = if (!isExpanded) index * 12f else 0f

    Box {
        // Main Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .graphicsLayer {
                    rotationZ = rotation
                    translationY = translationY
                }
                .clickable { onCardClick() } // Expand/Collapse toggle
                .animateContentSize(animationSpec = tween(500)), // Smooth size animation
            shape = RoundedCornerShape(if (isExpanded) dimens.x_16_dp else dimens.x_3_25),
            colors = CardDefaults.cardColors(containerColor = bgColor),
            elevation = CardDefaults.cardElevation(
                defaultElevation = if (isExpanded) dimens.x_4_dp else dimens.x_0_dp
            )
        ) {
            if (isExpanded) {
                // Expanded View: Image + Description
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(dimens.x_16_dp)
                ) {
                    AsyncImage(
                        model = cardData.image,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(dimens.x_18_0)
                            .clip(RoundedCornerShape(dimens.x_12_dp))
                    )

                    Spacer(modifier = Modifier.height(dimens.x_16_dp))

                    Text(
                        text = cardData.expandStateText ?: "",
                        style = MaterialTheme.typography.bodyLarge.copy(
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                    )
                }
            } else {
                // Collapsed View: Thumbnail + Title + Dropdown
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(dimens.x_2_75)
                        .padding(horizontal = dimens.x_16_dp, vertical = dimens.x_12_dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Thumbnail Image
                    AsyncImage(
                        model = cardData.image,
                        contentDescription = null,
                        modifier = Modifier
                            .size(dimens.x_32_dp)
                            .clip(CircleShape)
                            .border(
                                width = dimens.x_1_dp,
                                color = Color.White.copy(alpha = 0.8f),
                                shape = CircleShape
                            ),
                        contentScale = ContentScale.Crop
                    )

                    Spacer(modifier = Modifier.width(dimens.x_12_dp))

                    // Title text
                    Text(
                        text = cardData.collapsedStateText ?: "",
                        style = MaterialTheme.typography.bodyMedium.copy(
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        ),
                        modifier = Modifier.weight(1f)
                    )

                    // Dropdown indicator
                    Icon(
                        imageVector = Icons.Default.ArrowDropDown,
                        contentDescription = null,
                        tint = Color.White
                    )
                }
            }
        }

        // Semi-transparent overlay on expanded cards
        if (isExpanded) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Color.Black.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(dimens.x_16_dp)
                    )
            )
        }
    }
}
