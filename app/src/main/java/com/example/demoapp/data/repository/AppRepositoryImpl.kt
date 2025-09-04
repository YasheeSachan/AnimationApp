package com.example.demoapp.data.repository

import com.example.demoapp.data.remote.api.OnboardingResponseDto
import com.example.demoapp.data.remote.api.AppRemoteSource
import com.example.demoapp.domain.repository.AppRepository

/**
 * Repository implementation of [AppRepository].
 *
 * This class acts as the single source of truth for data required by the app.
 * It delegates data fetching to the provided [AppRemoteSource].
 *
 * Responsibilities:
 * - Abstracts the data layer for the rest of the application.
 * - Provides a clean API for fetching metadata.
 *
 * @param appRemoteSource The remote data source for making API calls.
 */
class AppRepositoryImpl(
    private val appRemoteSource: AppRemoteSource
) : AppRepository {

    override suspend fun getEducationMetadata(): OnboardingResponseDto {
        return appRemoteSource.getEducationMetadata()
    }
}