package com.example.demoapp.data.remote.api

import retrofit2.http.GET

interface AppService {

    @GET("_assets/shared/education-metadata.json")
    suspend fun getEducationMetadata(): OnboardingResponseDto
}