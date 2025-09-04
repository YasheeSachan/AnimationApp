package com.example.demoapp

import android.app.Application
import com.example.demoapp.di.networkModule
import com.example.demoapp.di.remoteSourceModule
import com.example.demoapp.di.repositoryModule
import com.example.demoapp.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin

// This is the application class for the Android app.
class DemoApplication: Application() {

    // The onCreate() method is called when the application is created.
    override fun onCreate() {
        super.onCreate()

        // Start Koin Dependency Injection
        startKoin {
            // Provide the Android context to Koin
            androidContext(this@DemoApplication)
            //Provide related dependencies.
            modules( remoteSourceModule, viewModelModule, repositoryModule, networkModule)
        }
    }
}