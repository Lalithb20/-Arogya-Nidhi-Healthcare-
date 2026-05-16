package com.example.arogyanidhi2.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.arogyanidhi2.utils.SampleData
import com.example.arogyanidhi2.utils.UserQuizData

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizScreen(
    onQuizComplete: (UserQuizData) -> Unit,
    onNavigateBack: () -> Unit
) {
    var step by remember { mutableStateOf(1) }
    var income by remember { mutableStateOf("") }
    var occupation by remember { mutableStateOf("") }
    var hasBPLCard by remember { mutableStateOf<Boolean?>(null) }
    var district by remember { mutableStateOf("") }
    var familyCategory by remember { mutableStateOf("") }

    val incomeOptions = listOf("Under 1 Lakh", "1–2.5 Lakhs", "2.5–5 Lakhs", "Above 5 Lakhs")
    val occupationOptions = listOf("Farmer", "Laborer", "Government Employee", "Private Employee", "Unemployed", "Senior Citizen")
    val categoryOptions = listOf("Children", "Women", "Senior Citizen", "Disabled Member", "General")

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Eligibility Quiz") },
                navigationIcon = {
                    if (step > 1) {
                        IconButton(onClick = { step-- }) {
                            Text("<") // Simplified back button
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            LinearProgressIndicator(
                progress = { step / 5f },
                modifier = Modifier.fillMaxWidth().height(8.dp),
            )
            Spacer(modifier = Modifier.height(24.dp))

            Text("Step $step of 5", style = MaterialTheme.typography.labelLarge)
            Spacer(modifier = Modifier.height(16.dp))

            when (step) {
                1 -> QuizStep(
                    question = "Select annual family income",
                    options = incomeOptions,
                    selectedOption = income,
                    onOptionSelected = { income = it }
                )
                2 -> QuizStep(
                    question = "Select occupation",
                    options = occupationOptions,
                    selectedOption = occupation,
                    onOptionSelected = { occupation = it }
                )
                3 -> Column {
                    Text(
                        "Do you have a BPL Card?",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )
                    Row {
                        FilterChip(
                            selected = hasBPLCard == true,
                            onClick = { hasBPLCard = true },
                            label = { Text("Yes") }
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        FilterChip(
                            selected = hasBPLCard == false,
                            onClick = { hasBPLCard = false },
                            label = { Text("No") }
                        )
                    }
                }
                4 -> QuizStep(
                    question = "Select district",
                    options = SampleData.districts,
                    selectedOption = district,
                    onOptionSelected = { district = it }
                )
                5 -> QuizStep(
                    question = "Family category",
                    options = categoryOptions,
                    selectedOption = familyCategory,
                    onOptionSelected = { familyCategory = it }
                )
            }

            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = {
                    if (step < 5) {
                        step++
                    } else {
                        onQuizComplete(UserQuizData(income, occupation, hasBPLCard ?: false, district, familyCategory))
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp).padding(top = 24.dp),
                enabled = isStepValid(step, income, occupation, hasBPLCard, district, familyCategory)
            ) {
                Text(if (step < 5) "Next" else "See Results", fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun QuizStep(
    question: String,
    options: List<String>,
    selectedOption: String,
    onOptionSelected: (String) -> Unit
) {
    Column {
        Text(
            question,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        options.forEach { option ->
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                RadioButton(
                    selected = (option == selectedOption),
                    onClick = { onOptionSelected(option) }
                )
                Text(
                    text = option,
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(start = 8.dp)
                )
            }
        }
    }
}

fun isStepValid(
    step: Int,
    income: String,
    occupation: String,
    hasBPLCard: Boolean?,
    district: String,
    familyCategory: String
): Boolean {
    return when (step) {
        1 -> income.isNotEmpty()
        2 -> occupation.isNotEmpty()
        3 -> hasBPLCard != null
        4 -> district.isNotEmpty()
        5 -> familyCategory.isNotEmpty()
        else -> false
    }
}
