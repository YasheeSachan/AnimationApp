package com.example.demoapp.di

import com.example.demoapp.data.remote.api.AppRemoteSource
import com.example.demoapp.data.repository.AppRepositoryImpl
import com.example.demoapp.domain.repository.AppRepository
import com.example.demoapp.presentation.animationAssignment.animation.AnimationViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module


val remoteSourceModule = module {
    factory { AppRemoteSource(get()) }
}

val repositoryModule = module {
    single<AppRepository> { AppRepositoryImpl(get()) }
}

val viewModelModule = module {
    viewModel { AnimationViewModel(get()) }
}