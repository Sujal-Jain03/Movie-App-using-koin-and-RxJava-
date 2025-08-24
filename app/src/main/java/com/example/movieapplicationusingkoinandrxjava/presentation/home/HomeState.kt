package com.example.movieapplicationusingkoinandrxjava.presentation.home

import com.example.movieapplicationusingkoinandrxjava.data.model.WatchContent
import com.example.movieapplicationusingkoinandrxjava.data.repository.WatchRepository

sealed class HomeState {
    object Loading: HomeState()
    data class Success(
        val movies:List<WatchContent>,
        val tvShows:List<WatchContent>
    ): HomeState()
    data class Error (val message: String): HomeState()
}