package com.example.movieapplicationusingkoinandrxjava.presentation.navigation

import android.widget.MediaController
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.movieapplicationusingkoinandrxjava.presentation.details.DetailScreen
import com.example.movieapplicationusingkoinandrxjava.presentation.home.HomeScreen
@Composable
fun WatchAppNavigation(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Screen.Home.route) {
        composable(Screen.Home.route) {
            HomeScreen { id, type ->
                navController.navigate(Screen.Details.createRoute(id, type))
            }
        }
        composable(
            route = Screen.Details.route,
            arguments = listOf(
                navArgument("contentId") { type = NavType.StringType },
                navArgument("contentType") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            DetailScreen(
                contentId = backStackEntry.arguments?.getString("contentId") ?: "",
                contentType = backStackEntry.arguments?.getString("contentType") ?: "",
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
