package com.example.module_practice_3.ui_practice1_to_practice6.navigations

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.module_practice_3.ui_practice1_to_practice6.components.demo.DetailsScreen
import com.example.module_practice_3.ui_practice1_to_practice6.components.demo.HomeScreen

object SimpleRoutes {
    const val HOME = "home"
    const val DETAILS = "details"
}

@Composable
fun SimpleNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = SimpleRoutes.HOME
    ) {
        composable(SimpleRoutes.HOME) {
            HomeScreen(
                onGoToDetails = { navController.navigate(SimpleRoutes.DETAILS) }
            )
        }
        composable(SimpleRoutes.DETAILS) {
            DetailsScreen(
                onBack = { navController.popBackStack() }
            )
        }
    }
}


