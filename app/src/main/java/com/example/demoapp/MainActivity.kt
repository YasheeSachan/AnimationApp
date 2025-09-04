package com.example.demoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.demoapp.navigation.AppNavHost
import com.example.demoapp.ui.theme.DemoAppTheme

// MainActivity is the entry point of the application.
class MainActivity : ComponentActivity() {

    // The onCreate() method is called when the activity is created.
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {

            // Apply the app's theme
            DemoAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { it ->

                    // Load the navigation graph for the app
                    AppNavHost()
                }
            }
        }
    }
}