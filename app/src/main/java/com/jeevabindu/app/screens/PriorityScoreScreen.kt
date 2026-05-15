package com.jeevabindu.app.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.jeevabindu.app.JeevaLogic
import com.jeevabindu.app.ui.theme.RedEmergency

@Composable
fun PriorityScoreScreen(navController: NavController) {
    val requests = JeevaLogic.mockRequests

    Column(Modifier.padding(16.dp)) {
        Text("Emergency Priority Feed", style = MaterialTheme.typography.headlineSmall)
        LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(requests) { req ->
                Card(Modifier.fillMaxWidth()) {
                    ListItem(
                        headlineContent = { Text("${req.hospital} - ${req.group}") },
                        supportingContent = { Text("Priority: ${req.priority}") },
                        trailingContent = {
                            val color = if(req.priority == "High") RedEmergency else Color.Gray
                            Text("ALERT", color = color)
                        }
                    )
                }
            }
        }
    }
}