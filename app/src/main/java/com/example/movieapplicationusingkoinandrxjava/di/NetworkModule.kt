package com.example.movieapplicationusingkoinandrxjava.di


import com.example.movieapplicationusingkoinandrxjava.data.api.WatchModeApi
import com.facebook.shimmer.BuildConfig
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import okio.Timeout
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.adapter.rxjava3.RxJava3CallAdapterFactory
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit


val networkModule= module {
    single{ provideAuthInterceptor() }
    single{ provideOkHttpClient(get()) }
    single {
        Retrofit.Builder()
            .baseUrl("https://api.themoviedb.org/3/")
            .client(get())
            .addConverterFactory(GsonConverterFactory.create())
            .addCallAdapterFactory(RxJava3CallAdapterFactory.create())
            .build()
    }
    single{
        get<Retrofit>().create(WatchModeApi::class.java)

    }
}

private fun provideOkHttpClient(authInterceptor: Interceptor)= OkHttpClient.Builder()
    .addInterceptor(authInterceptor)
    .addInterceptor(HttpLoggingInterceptor().apply{
        val isDebug = com.example.movieapplicationusingkoinandrxjava.BuildConfig.DEBUG
        level = if (isDebug) HttpLoggingInterceptor.Level.BODY else HttpLoggingInterceptor.Level.NONE
    })
    .connectTimeout(15, TimeUnit.SECONDS)
    .writeTimeout(15, TimeUnit.SECONDS)
    .readTimeout(15, TimeUnit.SECONDS)
    .build()

private fun provideAuthInterceptor() = Interceptor{chain->
    val original = chain.request()
    val originalUrl = original.url
    val url = originalUrl.newBuilder()
        .addQueryParameter("api_key","b0eb6401835cd9bc391aca99e7e6e857")
        .build()
    val request = original.newBuilder()
        .url(url)
        .build()
    chain.proceed(request)

}