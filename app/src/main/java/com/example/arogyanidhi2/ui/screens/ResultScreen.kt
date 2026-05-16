package com.example.arogyanidhi2.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.arogyanidhi2.data.model.Scheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultScreen(
    eligibleSchemes: List<Scheme>,
    isLoading: Boolean,
    onFindHospitals: () -> Unit,
    onNavigateHome: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Your Eligible Schemes") },
                actions = {
                    IconButton(onClick = onNavigateHome) {
                        Text("X") // Home icon substitute
                    }
                }
            )
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            if (isLoading) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("Calculating Eligibility...", style = MaterialTheme.typography.bodyLarge)
                }
            } else if (eligibleSchemes.isEmpty()) {
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "No specific schemes found based on your data.",
                        style = MaterialTheme.typography.titleMedium,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(onClick = onNavigateHome) {
                        Text("Back to Home")
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    item {
                        Text(
                            "Great News!",
                            style = MaterialTheme.typography.headlineSmall,
                            color = Color(0xFF4CAF50),
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "You qualify for the following government healthcare schemes:",
                            style = MaterialTheme.typography.bodyMedium,
                            modifier = Modifier.padding(top = 4.dp, bottom = 16.dp)
                        )
                    }

                    items(eligibleSchemes) { scheme ->
                        SchemeCard(scheme)
                    }

                    item {
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = onFindHospitals,
                            modifier = Modifier.fillMaxWidth().height(56.dp)
                        ) {
                            Text("Find Empaneled Hospitals", fontSize = 16.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SchemeCard(scheme: Scheme) {
    var expanded by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = { expanded = !expanded },
        elevation = CardDefaults.cardCardsElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = scheme.name,
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = scheme.description,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 8.dp)
            )

            AnimatedVisibility(visible = expanded) {
                Column(modifier = Modifier.padding(top = 16.dp)) {
                    Text("Benefits:", fontWeight = FontWeight.Bold)
                    Text(scheme.benefits, style = MaterialTheme.typography.bodySmall)
                    
                    Spacer(modifier = Modifier.height(12.dp))
                    Text("Documents Required:", fontWeight = FontWeight.Bold)
                    scheme.documentsRequired.forEach { doc ->
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("• ", fontWeight = FontWeight.Bold)
                            Text(doc, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }
            
            Text(
                text = if (expanded) "Show Less" else "Show Details & Documents",
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.secondary,
                modifier = Modifier.padding(top = 12.dp)
            )
        }
    }
}

@Composable
private fun CardDefaults.cardCardsElevation(dp: androidx.compose.ui.unit.Dp) = cardElevation(defaultElevation = dp)
