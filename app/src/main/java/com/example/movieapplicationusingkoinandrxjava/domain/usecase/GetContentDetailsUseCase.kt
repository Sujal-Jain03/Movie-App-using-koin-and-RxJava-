package com.example.movieapplicationusingkoinandrxjava.domain.usecase

import com.example.movieapplicationusingkoinandrxjava.data.model.WatchContent
import com.example.movieapplicationusingkoinandrxjava.data.repository.WatchRepository

class GetContentDetailsUseCase(private val repository: WatchRepository) {
    suspend operator fun invoke(contentId: String, isMovie: Boolean): WatchContent {
        return repository.getContentDetails(contentId, isMovie)

    }
}