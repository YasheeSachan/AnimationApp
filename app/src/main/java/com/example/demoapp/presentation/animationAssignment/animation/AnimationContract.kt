package com.example.demoapp.presentation.animationAssignment.animation

import com.example.demoapp.data.remote.api.CardDataDto
import com.example.demoapp.data.remote.api.OnboardingResponseDto

class AnimationContract {

    data class State(
        var list: OnboardingResponseDto? = null,
        val cards: List<CardDataDto>? = null,
        val currentCardIndex: Int = 0,
        val isCardExpanded: Boolean = false,
        val animationPhase: AnimationPhase = AnimationPhase.INTRO
    )

    enum class AnimationPhase {
        INTRO,
        CARDS_ANIMATION,
        COMPLETED
    }

}