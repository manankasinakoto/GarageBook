package com.example.garagebook

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.navigation.compose.*

import com.example.garagebook.ui.engine.EngineListScreen
import com.example.garagebook.ui.engine.EngineFormScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "engine_list") {
                    composable("engine_list") {
                        EngineListScreen(
                            onAddClick = { navController.navigate("engine_form") },
                            onEditClick = { navController.navigate("engine_form") }
                        )
                    }
                    composable("engine_form") {
                        EngineFormScreen()
                    }
                }
            }
        }
    }
}
