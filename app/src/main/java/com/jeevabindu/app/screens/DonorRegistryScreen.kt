package com.jeevabindu.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun DonorRegistryScreen(navController: NavController) {
    var name by remember { mutableStateOf("") }
    var bloodGroup by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }

    Column(Modifier.padding(24.dp).fillMaxSize()) {
        Text("Donor Registration", style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(16.dp))
        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Full Name") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = bloodGroup, onValueChange = { bloodGroup = it }, label = { Text("Blood Group (e.g. O+)") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(value = location, onValueChange = { location = it }, label = { Text("Location (Panchayat/Town)") }, modifier = Modifier.fillMaxWidth())

        Button(onClick = { navController.popBackStack() }, Modifier.fillMaxWidth().padding(top = 24.dp)) {
            Text("Register Donor")
        }
    }
}