package com.okeyo.matatutransport.ui.screens.reports

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.okeyo.matatutransport.components.MatuTrackDrawer
import com.okeyo.matatutransport.navigation.Screen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsScreen(navController: NavHostController) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val reports = listOf(
        ReportData("Accident", "Nairobi-Rongai Route", "Minor collision involving KCD 123G", "Pending"),
        ReportData("Traffic Delay", "Thika Road", "Heavy traffic due to road construction", "Resolved"),
        ReportData("Complaint", "Route 44", "Overcharging by conductor in vehicle KBA 456H", "Investigating"),
        ReportData("Mechanical", "Kitengela", "Vehicle KCP 789J broken down near Mlolongo", "In Progress")
    )

    MatuTrackDrawer(
        currentRoute = Screen.Reports.route,
        onNavigate = { route ->
            scope.launch { drawerState.close() }
            navController.navigate(route)
        },
        onLogout = { navController.navigate(Screen.Login.route) },
        drawerState = drawerState
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Incident Reports") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    }
                )
            },
            floatingActionButton = {
                FloatingActionButton(onClick = { /* Add Report */ }) {
                    Icon(Icons.Default.Add, contentDescription = "Add")
                }
            }
        ) { padding ->
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(reports) { report ->
                    ReportCard(report)
                }
            }
        }
    }
}

data class ReportData(val type: String, val location: String, val description: String, val status: String)

@Composable
fun ReportCard(report: ReportData) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.Warning, contentDescription = null, tint = Color.Red, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(report.type, fontWeight = FontWeight.Bold, fontSize = 16.sp)
                }
                Surface(
                    color = when(report.status) {
                        "Resolved" -> Color(0xFFE8F5E9)
                        "Pending" -> Color(0xFFFFEBEE)
                        else -> Color(0xFFFFF3E0)
                    },
                    shape = MaterialTheme.shapes.small
                ) {
                    Text(
                        text = report.status,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        color = when(report.status) {
                            "Resolved" -> Color(0xFF2E7D32)
                            "Pending" -> Color(0xFFC62828)
                            else -> Color(0xFFEF6C00)
                        },
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text("Location: ${report.location}", fontWeight = FontWeight.Medium, fontSize = 14.sp)
            Text(report.description, color = Color.Gray, fontSize = 14.sp)
        }
    }
}
