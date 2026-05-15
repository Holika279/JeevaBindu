package com.jeevabindu.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.jeevabindu.app.ui.theme.GreenAvailable

@Composable
fun EligibilityScreen(navController: NavController) {
    Column(Modifier.padding(24.dp)) {
        Text("Eligibility Status", style = MaterialTheme.typography.headlineMedium)
        Card(Modifier.fillMaxWidth().padding(top = 16.dp)) {
            Column(Modifier.padding(16.dp)) {
                Text("Last Donation: 120 Days ago")
                Text("Status: ELIGIBLE", color = GreenAvailable, fontWeight = FontWeight.Bold)
                Text("Next Eligible Date: Today")
            }
        }
        Button(onClick = { navController.popBackStack() }, Modifier.padding(top = 24.dp)) {
            Text("Back")
        }
    }
}