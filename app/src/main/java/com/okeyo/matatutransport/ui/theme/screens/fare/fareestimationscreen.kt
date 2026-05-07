package com.okeyo.matatutransport.ui.theme.screens.fare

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
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FareEstimatorScreen(navController: NavHostController) {
    val scope = rememberCoroutineScope()
    var fromLocation by remember { mutableStateOf("") }
    var toLocation by remember { mutableStateOf("") }
    var selectedTime by remember { mutableStateOf("Morning") }
    var estimatedFare by remember { mutableStateOf<Int?>(null) }
    var isCalculating by remember { mutableStateOf(false) }

    val timeSlots = listOf("Morning", "Afternoon", "Evening", "Night")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Fare Estimator") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    verticalArrangement = Arrangement.spacedBy(20.dp)
                ) {
                    Text(
                        "Calculate Your Fare",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )

                    // From Location
                    OutlinedTextField(
                        value = fromLocation,
                        onValueChange = { fromLocation = it },
                        label = { Text("From") },
                        leadingIcon = { Icon(Icons.Filled.LocationOn, null) },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Enter starting point") }
                    )

                    // To Location
                    OutlinedTextField(
                        value = toLocation,
                        onValueChange = { toLocation = it },
                        label = { Text("To") },
                        leadingIcon = { Icon(Icons.Filled.Flag, null) },
                        modifier = Modifier.fillMaxWidth(),
                        placeholder = { Text("Enter destination") }
                    )

                    // Time Selection
                    Column {
                        Text("Time of Day", fontWeight = FontWeight.Medium)
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            timeSlots.forEach { time ->
                                FilterChip(
                                    selected = selectedTime == time,
                                    onClick = { selectedTime = time },
                                    label = { Text(time) }
                                )
                            }
                        }
                    }

                    // Calculate Button
                    Button(
                        onClick = {
                            isCalculating = true
                            // Simulate calculation
                            scope.launch {
                                kotlinx.coroutines.delay(1000)
                                // Simple fare calculation logic
                                estimatedFare = (100..300).random()
                                isCalculating = false
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp),
                        enabled = fromLocation.isNotEmpty() && toLocation.isNotEmpty()
                    ) {
                        if (isCalculating) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(24.dp),
                                color = MaterialTheme.colorScheme.onPrimary
                            )
                        } else {
                            Icon(Icons.Filled.Calculate, null)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text("Calculate Fare", fontSize = 16.sp)
                        }
                    }

                    // Result
                    estimatedFare?.let { fare ->
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            color = Color(0xFF4CAF50).copy(alpha = 0.1f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Column(
                                modifier = Modifier.padding(20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    "Estimated Fare",
                                    color = Color.Gray,
                                    fontSize = 14.sp
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    "KSh $fare",
                                    fontSize = 36.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF4CAF50)
                                )
                                Text(
                                    "for $selectedTime trip",
                                    color = Color.Gray,
                                    fontSize = 12.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
