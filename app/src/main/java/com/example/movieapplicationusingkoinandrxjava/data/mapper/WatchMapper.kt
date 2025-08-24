package com.example.movieapplicationusingkoinandrxjava.data.mapper

import com.example.movieapplicationusingkoinandrxjava.data.model.WatchContent
import com.example.movieapplicationusingkoinandrxjava.data.model.response.WatchContentListResponse
import com.example.movieapplicationusingkoinandrxjava.data.model.response.WatchContentResponse

class WatchMapper(){
     fun mapResponseToWatchContent(input: WatchContentResponse): WatchContent{
         val isTvShow = input.first_air_date!=null
         val title = input.title?:input.name?:""
         val posterUrl = input.poster_path?.let{path->"https://image.tmdb.org/t/p/w500$path"}?:""
         val description = input.overview ?: ""
         val releaseDate = input.release_date ?: input.first_air_date ?: ""
         return WatchContent(
             id = input.id,
             title = title,
             posterUrl = posterUrl,
             description = description,
             releaseDate = releaseDate,
             type = if (isTvShow) "TV Show" else "Movie",
             isMovie = !isTvShow
         )

     }
    fun mapResponseListToWatchContent(input: List<WatchContentResponse>): List<WatchContent>{
        return input.map{mapResponseToWatchContent(it)}

    }


 }
