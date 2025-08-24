package com.example.movieapplicationusingkoinandrxjava.presentation.navigation

sealed class Screen(val route:String) {
    data object Home: Screen("Home")
    data object Details : Screen("Details/{contentId}/{contentType}") {
        fun createRoute(contentId: String, contentType: String) = "Details/$contentId/$contentType"
    }

}