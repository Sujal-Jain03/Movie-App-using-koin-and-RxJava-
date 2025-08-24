package com.example.movieapplicationusingkoinandrxjava.data.model

data class WatchContent(
    val id: Int?,
    val title: String,
    val posterUrl: String,
    val description: String,
    val releaseDate: String,
    val type: String,
    val isMovie: Boolean
)
