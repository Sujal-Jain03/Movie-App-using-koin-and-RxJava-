package com.example.movieapplicationusingkoinandrxjava.presentation.home

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import org.koin.androidx.compose.koinViewModel
import androidx.compose.runtime.getValue
import com.example.movieapplicationusingkoinandrxjava.presentation.home.component.ContentGrid
import com.example.movieapplicationusingkoinandrxjava.presentation.home.component.ErrorContent
import com.example.movieapplicationusingkoinandrxjava.presentation.home.component.HomeTopBar
import com.example.movieapplicationusingkoinandrxjava.presentation.home.component.ShimmerEffect
import com.example.movieapplicationusingkoinandrxjava.utilis.ContentType
@Composable
fun HomeScreen(
    viewModel: HomeViewModel = koinViewModel(),
    onNavigateToDetails: (String, String) -> Unit // ← Now takes (id, type)
) {
    val state by viewModel.state.collectAsState()
    val contentType by viewModel.contentType.collectAsState()

    Column {
        HomeTopBar(
            selectedType = contentType,
            onTypeSelected = viewModel::setContentType
        )

        AnimatedContent(targetState = state) { currentState ->
            when (currentState) {
                is HomeState.Loading -> ShimmerEffect()
                is HomeState.Success -> {
                    val content = when (contentType) {
                        ContentType.MOVIES -> currentState.movies
                        ContentType.TV_SHOWS -> currentState.tvShows
                    }
                    ContentGrid(
                        contents = content,
                        onItemClick = { id, isMovie ->
                            val type = if (isMovie) "movie" else "tv"
                            onNavigateToDetails(id, type)
                        }
                    )
                }
                is HomeState.Error -> {
                    ErrorContent(
                        message = currentState.message,
                        onRetry = { viewModel.loadContent() }
                    )
                }
            }
        }
    }
}
