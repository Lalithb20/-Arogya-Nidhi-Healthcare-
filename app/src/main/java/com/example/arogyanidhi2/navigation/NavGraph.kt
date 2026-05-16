package com.example.arogyanidhi2.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.arogyanidhi2.ui.screens.HomeScreen
import com.example.arogyanidhi2.ui.screens.HospitalFinderScreen
import com.example.arogyanidhi2.ui.screens.QuizScreen
import com.example.arogyanidhi2.ui.screens.ResultScreen
import com.example.arogyanidhi2.viewmodel.HealthViewModel

@Composable
fun NavGraph(navController: NavHostController, viewModel: HealthViewModel) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onGetStartedClick = { navController.navigate(Screen.Quiz.route) }
            )
        }
        composable(Screen.Quiz.route) {
            QuizScreen(
                onQuizComplete = { data ->
                    viewModel.updateQuizData(data)
                    viewModel.calculateEligibility()
                    navController.navigate(Screen.Result.route)
                },
                onNavigateBack = { navController.popBackStack() }
            )
        }
        composable(Screen.Result.route) {
            val eligibleSchemes by viewModel.eligibleSchemes.collectAsState()
            val isLoading by viewModel.isLoading.collectAsState()
            ResultScreen(
                eligibleSchemes = eligibleSchemes,
                isLoading = isLoading,
                onFindHospitals = { navController.navigate(Screen.HospitalFinder.route) },
                onNavigateHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }
        composable(Screen.HospitalFinder.route) {
            val hospitals by viewModel.hospitals.collectAsState()
            HospitalFinderScreen(
                hospitals = hospitals,
                onSearch = { district -> viewModel.searchHospitals(district) },
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
