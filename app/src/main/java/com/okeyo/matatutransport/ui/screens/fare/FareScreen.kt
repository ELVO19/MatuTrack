package com.okeyo.matatutransport.ui.screens.fare

import androidx.compose.foundation.layout.*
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
import com.okeyo.matatutransport.components.MatuTrackDrawer
import com.okeyo.matatutransport.navigation.Screen
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FareScreen(navController: NavHostController) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    
    var fromLocation by remember { mutableStateOf("") }
    var toLocation by remember { mutableStateOf("") }
    var estimatedFare by remember { mutableStateOf<Int?>(null) }
    var isCalculating by remember { mutableStateOf(false) }

    MatuTrackDrawer(
        currentRoute = Screen.Fare.route,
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
                    title = { Text("Fare Estimator") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    }
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(24.dp)) {
                        Text("Calculate Estimated Fare", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        OutlinedTextField(
                            value = fromLocation,
                            onValueChange = { fromLocation = it },
                            label = { Text("From (Origin)") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedTextField(
                            value = toLocation,
                            onValueChange = { toLocation = it },
                            label = { Text("To (Destination)") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        Button(
                            onClick = {
                                scope.launch {
                                    isCalculating = true
                                    delay(1000)
                                    estimatedFare = (80..150).random()
                                    isCalculating = false
                                }
                            },
                            modifier = Modifier.fillMaxWidth().height(50.dp),
                            enabled = fromLocation.isNotEmpty() && toLocation.isNotEmpty()
                        ) {
                            if (isCalculating) {
                                CircularProgressIndicator(modifier = Modifier.size(24.dp), color = Color.White)
                            } else {
                                Text("Estimate Fare")
                            }
                        }
                    }
                }

                estimatedFare?.let { fare ->
                    Spacer(modifier = Modifier.height(32.dp))
                    Text("Estimated Fare", color = Color.Gray)
                    Text("KSh $fare", fontSize = 48.sp, fontWeight = FontWeight.Black, color = MaterialTheme.colorScheme.primary)
                    Text("Note: Fares may vary based on traffic and demand.", fontSize = 12.sp, color = Color.Gray)
                }
            }
        }
    }
}
