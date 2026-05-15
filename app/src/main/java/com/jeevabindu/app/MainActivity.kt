package com.jeevabindu.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.*
import com.jeevabindu.app.ui.theme.JeevaBinduTheme
import com.jeevabindu.app.screens.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JeevaBinduTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "home") {
                    composable("home") { HomeScreen(navController) }
                    composable("emergency") { EmergencyAlertScreen(navController) }
                    composable("registry") { DonorRegistryScreen(navController) }
                    composable("tracking") { LiveTrackingScreen(navController) }
                    composable("eligibility") { EligibilityScreen(navController) }
                    composable("priority") { PriorityScoreScreen(navController) }
                }
            }
        }
    }
}