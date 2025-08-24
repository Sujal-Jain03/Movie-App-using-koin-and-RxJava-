package com.example.movieapplicationusingkoinandrxjava.data.repository

import com.example.movieapplicationusingkoinandrxjava.data.model.WatchContent
import io.reactivex.rxjava3.core.Single

interface WatchRepository {
    fun getMoviesAndTvSHows(): Single<Pair<List<WatchContent>,List<WatchContent>>>

    suspend fun getContentDetails(contentId:String,isMovie:Boolean): WatchContent

}