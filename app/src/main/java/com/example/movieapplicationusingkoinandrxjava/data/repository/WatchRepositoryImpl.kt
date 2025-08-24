package com.example.movieapplicationusingkoinandrxjava.data.repository

import com.example.movieapplicationusingkoinandrxjava.data.api.WatchModeApi
import com.example.movieapplicationusingkoinandrxjava.data.mapper.WatchMapper
import com.example.movieapplicationusingkoinandrxjava.data.model.WatchContent
import io.reactivex.rxjava3.core.Single

class WatchRepositoryImpl(
    private val api: WatchModeApi ,
    private val mapper: WatchMapper
) : WatchRepository {
    override fun getMoviesAndTvSHows(): Single<Pair<List<WatchContent>, List<WatchContent>>> {
        return Single.zip(
            api.getMovies()
                .map{mapper.mapResponseListToWatchContent(it.results ?: emptyList())},
            api.getTvShows()
                .map{mapper.mapResponseListToWatchContent(it.results ?: emptyList())}
        ){
            movies,tvShow->
            Pair(movies,tvShow)
        }
    }

    override suspend fun getContentDetails(
        contentId: String,
        isMovie: Boolean
    ): WatchContent {
        val id = contentId.toIntOrNull()
            ?: throw IllegalArgumentException("Invalid content id: $contentId")
        val detail = if (isMovie) {
            api.getMovieDetails(id)
        } else {
            api.getTvShowDetails(id)
        }
        return mapper.mapResponseToWatchContent(detail)
    }

}

