package com.example.arogyanidhi2.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Quiz : Screen("quiz")
    object Result : Screen("result")
    object HospitalFinder : Screen("hospital_finder")
}
