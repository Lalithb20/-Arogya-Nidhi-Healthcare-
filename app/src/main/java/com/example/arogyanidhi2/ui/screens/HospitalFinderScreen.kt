package com.example.arogyanidhi2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.arogyanidhi2.data.model.Hospital
import com.example.arogyanidhi2.utils.SampleData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HospitalFinderScreen(
    hospitals: List<Hospital>,
    onSearch: (String) -> Unit,
    onNavigateBack: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var showDistrictMenu by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Find Hospitals") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Text("<")
                    }
                }
            )
        }
    ) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding).padding(16.dp)) {
            Box(modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(
                    onClick = { showDistrictMenu = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (searchQuery.isEmpty()) "Select District" else "District: $searchQuery")
                }
                DropdownMenu(
                    expanded = showDistrictMenu,
                    onDismissRequest = { showDistrictMenu = false },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SampleData.districts.forEach { district ->
                        DropdownMenuItem(
                            text = { Text(district) },
                            onClick = {
                                searchQuery = district
                                onSearch(district)
                                showDistrictMenu = false
                            }
                        )
                    }
                    DropdownMenuItem(
                        text = { Text("Show All") },
                        onClick = {
                            searchQuery = ""
                            onSearch("")
                            showDistrictMenu = false
                        }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (hospitals.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No hospitals found in this district.")
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    items(hospitals) { hospital ->
                        HospitalCard(hospital)
                    }
                }
            }
        }
    }
}

@Composable
fun HospitalCard(hospital: Hospital) {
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
                Text(
                    text = hospital.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    color = if (hospital.isGovernment) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.secondaryContainer,
                    shape = MaterialTheme.shapes.extraSmall
                ) {
                    Text(
                        text = if (hospital.isGovernment) "Govt" else "Private",
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(hospital.address, style = MaterialTheme.typography.bodySmall)
            Text("Phone: ${hospital.phoneNumber}", style = MaterialTheme.typography.bodySmall)
            
            Spacer(modifier = Modifier.height(8.dp))
            Text("Accepted Schemes:", style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.Bold)
            Text(
                hospital.acceptedSchemes.joinToString(", "),
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}
