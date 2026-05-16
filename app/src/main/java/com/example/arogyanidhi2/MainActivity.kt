package com.example.arogyanidhi2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.rememberNavController
import com.example.arogyanidhi2.data.local.AppDatabase
import com.example.arogyanidhi2.data.repository.HealthRepository
import com.example.arogyanidhi2.navigation.NavGraph
import com.example.arogyanidhi2.ui.theme.ArogyaNidhiTheme
import com.example.arogyanidhi2.viewmodel.HealthViewModel
import com.example.arogyanidhi2.viewmodel.HealthViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val database = AppDatabase.getDatabase(this)
        val repository = HealthRepository(database.healthDao())
        val factory = HealthViewModelFactory(repository)
        val viewModel = ViewModelProvider(this, factory)[HealthViewModel::class.java]

        setContent {
            ArogyaNidhiTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavGraph(
                        navController = navController,
                        viewModel = viewModel
                    )
                }
            }
        }
    }
}
