package com.example.demoapp.data.remote.api

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Remote data source responsible for fetching data from the API.
 *
 * @param demoAppService The service interface that handles API calls.
 */
class AppRemoteSource(private val demoAppService: AppService) {

    suspend fun getEducationMetadata() = withContext(Dispatchers.IO) {
        demoAppService.getEducationMetadata()
    }

}