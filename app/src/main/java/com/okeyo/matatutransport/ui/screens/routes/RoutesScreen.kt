package com.okeyo.matatutransport.ui.screens.routes

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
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
fun RoutesScreen(navController: NavHostController) {
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    val routes = listOf(
        RouteData("Nairobi", "Rongai", "KSh 100", "Active"),
        RouteData("Nairobi", "Thika", "KSh 80", "Active"),
        RouteData("Nairobi", "Kitengela", "KSh 120", "Busy"),
        RouteData("Nairobi", "Ngong", "KSh 100", "Active"),
        RouteData("Nairobi", "Kiambu", "KSh 70", "Active")
    )

    MatuTrackDrawer(
        currentRoute = Screen.Routes.route,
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
                    title = { Text("Matatu Routes") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menu")
                        }
                    },
                    actions = {
                        IconButton(onClick = { /* Search */ }) {
                            Icon(Icons.Default.MoreVert, contentDescription = null)
                        }
                    }
                )
            },
            floatingActionButton = {
                FloatingActionButton(onClick = { /* Add Route */ }) {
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
                items(routes) { route ->
                    RouteCard(route)
                }
            }
        }
    }
}

data class RouteData(val start: String, val end: String, val fare: String, val status: String)

@Composable
fun RouteCard(route: RouteData) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text("${route.start} → ${route.end}", fontWeight = FontWeight.Bold, fontSize = 18.sp)
                Text("Standard Fare: ${route.fare}", color = Color.Gray, fontSize = 14.sp)
            }
            Surface(
                color = if (route.status == "Active") Color(0xFFE8F5E9) else Color(0xFFFFF3E0),
                shape = MaterialTheme.shapes.small
            ) {
                Text(
                    text = route.status,
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                    color = if (route.status == "Active") Color(0xFF2E7D32) else Color(0xFFEF6C00),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
