package com.jeevabindu.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.jeevabindu.app.ui.theme.GreenAvailable

@Composable
fun LiveTrackingScreen(navController: NavController) {
    var isResponding by remember { mutableStateOf(false) }

    Column(Modifier.padding(24.dp)) {
        Text("Active Responses", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        Text("Request: O+ Needed at City Hospital")

        Button(
            onClick = { isResponding = !isResponding },
            colors = ButtonDefaults.buttonColors(containerColor = if(isResponding) GreenAvailable else MaterialTheme.colorScheme.primary),
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp)
        ) {
            Text(if(isResponding) "✓ Response Recorded" else "I'M COMING")
        }
    }
}