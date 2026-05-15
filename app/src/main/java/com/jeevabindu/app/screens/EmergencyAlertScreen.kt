package com.jeevabindu.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.jeevabindu.app.ui.theme.RedEmergency

@Composable
fun EmergencyAlertScreen(navController: NavController) {
    var hospital by remember { mutableStateOf("") }
    var groupNeeded by remember { mutableStateOf("") }

    Column(Modifier.padding(24.dp)) {
        Text("Create Blood Request", color = RedEmergency, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(value = hospital, onValueChange = { hospital = it }, label = { Text("Hospital Name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = groupNeeded, onValueChange = { groupNeeded = it }, label = { Text("Blood Group Required") }, modifier = Modifier.fillMaxWidth())

        Button(onClick = { navController.popBackStack() },
            colors = ButtonDefaults.buttonColors(containerColor = RedEmergency),
            modifier = Modifier.fillMaxWidth().padding(top = 24.dp)) {
            Text("Broadcast Alert")
        }
    }
}