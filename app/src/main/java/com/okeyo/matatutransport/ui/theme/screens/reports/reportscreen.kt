package com.okeyo.matutrack.ui.screens.reports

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

data class Report(
    val id: Int,
    val type: String, // Accident, Delay, Traffic, Complaint
    val description: String,
    val location: String,
    val date: String,
    val severity: String // Low, Medium, High
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportsScreen(navController: NavHostController) {
    var showAddDialog by remember { mutableStateOf(false) }

    val reports = listOf(
        Report(1, "Accident", "Minor collision at junction", "Nairobi CBD", "2024-01-15", "High"),
        Report(2, "Delay", "Heavy traffic congestion", "Thika Road", "2024-01-14", "Medium"),
        Report(3, "Complaint", "Rude driver behavior", "Route A", "2024-01-13", "Low"),
        Report(4, "Traffic", "Road construction", "Ngong Road", "2024-01-12", "Medium")
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Reports") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Filled.Add, "Add Report")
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
            items(reports) { report ->
                ReportCard(report)
            }
        }
    }

    if (showAddDialog) {
        AddReportDialog(onDismiss = { showAddDialog = false })
    }
}

@Composable
fun ReportCard(report: Report) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        when (report.type) {
                            "Accident" -> Icons.Filled.Warning
                            "Delay" -> Icons.Filled.AccessTime
                            "Traffic" -> Icons.Filled.Traffic
                            else -> Icons.Filled.Report
                        },
                        contentDescription = null,
                        tint = when (report.severity) {
                            "High" -> Color(0xFFF44336)
                            "Medium" -> Color(0xFFFF9800)
                            else -> Color(0xFF4CAF50)
                        },
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        report.type,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                SeverityBadge(report.severity)
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                report.description,
                color = Color.Gray,
                fontSize = 14.sp
            )

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Filled.LocationOn,
                        contentDescription = null,
                        tint = Color.Gray,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(report.location, color = Color.Gray, fontSize = 12.sp)
                }
                Text(report.date, color = Color.Gray, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun SeverityBadge(severity: String) {
    Surface(
        color = when (severity) {
            "High" -> Color(0xFFF44336).copy(alpha = 0.2f)
            "Medium" -> Color(0xFFFF9800).copy(alpha = 0.2f)
            else -> Color(0xFF4CAF50).copy(alpha = 0.2f)
        },
        shape = RoundedCornerShape(8.dp)
    ) {
        Text(
            text = severity,
            color = when (severity) {
                "High" -> Color(0xFFF44336)
                "Medium" -> Color(0xFFFF9800)
                else -> Color(0xFF4CAF50)
            },
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
fun AddReportDialog(onDismiss: () -> Unit) {
    var reportType by remember { mutableStateOf("Accident") }
    var description by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var severity by remember { mutableStateOf("Medium") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Add New Report") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                var expandedType by remember { mutableStateOf(false) }
                ExposedDropdownMenuBox(
                    expanded = expandedType,
                    onExpandedChange = { expandedType = it }
                ) {
                    OutlinedTextField(
                        value = reportType,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Report Type") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedType) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = expandedType,
                        onDismissRequest = { expandedType = false }
                    ) {
                        listOf("Accident", "Delay", "Traffic", "Complaint").forEach { type ->
                            DropdownMenuItem(
                                text = { Text(type) },
                                onClick = {
                                    reportType = type
                                    expandedType = false
                                }
                            )
                        }
                    }
                }

                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Description") },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3
                )

                OutlinedTextField(
                    value = location,
                    onValueChange = { location = it },
                    label = { Text("Location") },
                    modifier = Modifier.fillMaxWidth()
                )

                var expandedSeverity by remember { mutableStateOf(false) }
                ExposedDropdownMenuBox(
                    expanded = expandedSeverity,
                    onExpandedChange = { expandedSeverity = it }
                ) {
                    OutlinedTextField(
                        value = severity,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Severity") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedSeverity) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor()
                    )
                    ExposedDropdownMenu(
                        expanded = expandedSeverity,
                        onDismissRequest = { expandedSeverity = false }
                    ) {
                        listOf("Low", "Medium", "High").forEach { sev ->
                            DropdownMenuItem(
                                text = { Text(sev) },
                                onClick = {
                                    severity = sev
                                    expandedSeverity = false
                                }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("Submit")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}