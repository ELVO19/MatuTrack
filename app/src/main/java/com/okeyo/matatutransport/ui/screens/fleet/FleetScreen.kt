package com.okeyo.matatutransport.ui.screens.fleet

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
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
fun FleetScreen(navController: NavHostController) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val vehicles = listOf(
        VehicleData("KCD 123G", "John Doe", "14 Seater", "Active"),
        VehicleData("KBA 456H", "Jane Smith", "33 Seater", "Active"),
        VehicleData("KCP 789J", "Peter Kamau", "14 Seater", "Offline"),
        VehicleData("KCQ 012K", "Mary Wambui", "14 Seater", "Active"),
        VehicleData("KDB 345L", "James Omondi", "29 Seater", "Active")
    )

    MatuTrackDrawer(
        currentRoute = Screen.Fleet.route,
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
                    title = { Text("Fleet Management") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    }
                )
            },
            floatingActionButton = {
                FloatingActionButton(onClick = { /* Add Vehicle */ }) {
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
                items(vehicles) { vehicle ->
                    VehicleCard(vehicle)
                }
            }
        }
    }
}

data class VehicleData(val plate: String, val driver: String, val capacity: String, val status: String)

@Composable
fun VehicleCard(vehicle: VehicleData) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(vehicle.plate, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("Driver: ${vehicle.driver}", color = Color.Gray, fontSize = 14.sp)
                Text("Capacity: ${vehicle.capacity}", color = Color.Gray, fontSize = 14.sp)
            }
            Surface(
                color = if (vehicle.status == "Active") Color(0xFFE8F5E9) else Color(0xFFFFEBEE),
                shape = MaterialTheme.shapes.small
            ) {
                Text(
                    text = vehicle.status,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    color = if (vehicle.status == "Active") Color(0xFF2E7D32) else Color(0xFFC62828),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
