package com.example.demoapp.domain.repository

import com.example.demoapp.data.remote.api.OnboardingResponseDto

interface AppRepository {

    suspend fun getEducationMetadata(): OnboardingResponseDto

}