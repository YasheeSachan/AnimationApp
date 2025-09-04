package com.example.demoapp.presentation.animationAssignment.animation

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.demoapp.data.remote.api.OnboardingResponseDto
import com.example.demoapp.domain.repository.AppRepository
import kotlinx.coroutines.launch

/**
 * ViewModel responsible for managing the state of the Animation screen.
 * It fetches onboarding/education metadata from the repository
 * and exposes the data to the UI as a state.
 */
class AnimationViewModel(
    private val appRepository: AppRepository
) : ViewModel() {

    // Holds the current UI state of the animation screen
    var state by mutableStateOf(AnimationContract.State())

    init {
        // Fetch initial mock data when ViewModel is created
        fetchCardMetadata()
    }

    /**
     * Fetches onboarding/education metadata from the repository.
     * Updates the [state] once the data is successfully retrieved.
     */
    private fun fetchCardMetadata() {
        var apiResponse: OnboardingResponseDto? = null

        // Launch a coroutine tied to the ViewModel lifecycle
        viewModelScope.launch {
            apiResponse = appRepository.getEducationMetadata()
            Log.d("AnimationViewModel", "API Response: $apiResponse")
        }.invokeOnCompletion {
            apiResponse?.let { response ->
                // Update the state with the API response
                state = state.copy(
                    list = response,
                    cards = response.data?.manualBuyEducationData?.educationCardList
                )
                Log.d("AnimationViewModel", "Data stored in state: ${state.list}")
            }
        }
    }
}
