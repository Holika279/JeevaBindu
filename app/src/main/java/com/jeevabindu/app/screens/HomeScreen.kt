package com.jeevabindu.app.screens

import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.*
import androidx.compose.ui.graphics.*
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.*
import androidx.navigation.NavController
import com.jeevabindu.app.ui.theme.RedEmergency

@Composable
fun HomeScreen(navController: NavController) {
    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF5F5F5))) {
        // Gradient Header
        Box(modifier = Modifier.fillMaxWidth().height(220.dp)
            .background(Brush.verticalGradient(listOf(RedEmergency, Color(0xFFFF8A80)))),
            contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("JEEVA BINDU", fontSize = 34.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                Text("Rapid Blood Donor Response System", color = Color.White, fontSize = 14.sp)
            }
        }

        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                MenuCard("Emergency Alert", Icons.Default.Warning, Modifier.weight(1f)) { navController.navigate("emergency") }
                MenuCard("Donor Registry", Icons.Default.PersonAdd, Modifier.weight(1f)) { navController.navigate("registry") }
            }
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                MenuCard("Live Tracking", Icons.Default.LocationOn, Modifier.weight(1f)) { navController.navigate("tracking") }
                MenuCard("Eligibility", Icons.Default.CheckCircle, Modifier.weight(1f)) { navController.navigate("eligibility") }
            }
            MenuCard("Priority System Feed", Icons.Default.Stream, Modifier.fillMaxWidth()) { navController.navigate("priority") }
        }
    }
}

@Composable
fun MenuCard(title: String, icon: androidx.compose.ui.graphics.vector.ImageVector, modifier: Modifier, onClick: () -> Unit) {
    Card(modifier = modifier.height(110.dp).clickable { onClick() },
        shape = RoundedCornerShape(16.dp), elevation = CardDefaults.cardElevation(6.dp)) {
        Column(Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
            Icon(icon, contentDescription = null, tint = RedEmergency, modifier = Modifier.size(32.dp))
            Spacer(Modifier.height(8.dp))
            Text(title, fontWeight = FontWeight.Bold, fontSize = 13.sp)
        }
    }
}