package com.okeyo.matutrack.ui.screens.fleet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController

data class Vehicle(
    val id: Int,
    val plateNumber: String,
    val driver: String,
    val capacity: Int,
    val status: String, // Active, Offline, Maintenance
    val route: String,
    val lastSeen: String
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FleetScreen(navController: NavHostController) {
    var showAddDialog by remember { mutableStateOf(false) }

    val vehicles = listOf(
        Vehicle(1, "KCA 123A", "John Kamau", 14, "Active", "Route A", "2 mins ago"),
        Vehicle(2, "KCB 456B", "Peter Ochieng", 14, "Active", "Route B", "5 mins ago"),
        Vehicle(3, "KCC 789C", "Mary Wanjiku", 14, "Offline", "-", "2 hours ago"),
        Vehicle(4, "KCD 321D", "James Mwangi", 14, "Maintenance", "-", "1 day ago"),
        Vehicle(5, "KCE 654E", "Sarah Njeri", 14, "Active", "Route C", "Just now")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Fleet Management") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Filled.Add, "Add Vehicle")
            }
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(vehicles) { vehicle ->
                VehicleCard(vehicle)
            }
        }
    }
}

@Composable
fun VehicleCard(vehicle: Vehicle) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Vehicle Icon
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(
                        color = when (vehicle.status) {
                            "Active" -> Color(0xFF4CAF50).copy(alpha = 0.2f)
                            "Offline" -> Color(0xFF9E9E9E).copy(alpha = 0.2f)
                            else -> Color(0xFFFF9800).copy(alpha = 0.2f)
                        },
                        shape = RoundedCornerShape(8.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Filled.DirectionsBus,
                    contentDescription = null,
                    tint = when (vehicle.status) {
                        "Active" -> Color(0xFF4CAF50)
                        "Offline" -> Color(0xFF9E9E9E)
                        else -> Color(0xFFFF9800)
                    },
                    modifier = Modifier.size(32.dp)
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            // Vehicle Info
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = vehicle.plateNumber,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Filled.Person,
                        contentDescription = null,
                        tint = Color.Gray,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(vehicle.driver, color = Color.Gray, fontSize = 14.sp)
                }
                Spacer(modifier = Modifier.height(4.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Filled.People,
                        contentDescription = null,
                        tint = Color.Gray,
                        modifier = Modifier.size(16.dp)
                    )
                    Text("${vehicle.capacity} seats", color = Color.Gray, fontSize = 14.sp)
                }
            }

            // Status
            Column(horizontalAlignment = Alignment.End) {
                StatusChip(vehicle.status)
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = vehicle.lastSeen,
                    color = Color.Gray,
                    fontSize = 12.sp
                )
            }
        }
    }
}

@Composable
fun StatusChip(status: String) {
    Surface(
        color = when (status) {
            "Active" -> Color(0xFF4CAF50).copy(alpha = 0.2f)
            "Offline" -> Color(0xFF9E9E9E).copy(alpha = 0.2f)
            else -> Color(0xFFFF9800).copy(alpha = 0.2f)
        },
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = status,
            color = when (status) {
                "Active" -> Color(0xFF4CAF50)
                "Offline" -> Color(0xFF9E9E9E)
                else -> Color(0xFFFF9800)
            },
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}