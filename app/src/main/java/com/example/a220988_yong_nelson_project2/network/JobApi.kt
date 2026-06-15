package com.example.a220988_yong_nelson_project2.network

import com.example.a220988_yong_nelson_project2.model.RemoteJobApiModel
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface JobApi {
    @GET("jobs")
    suspend fun getLiveRemoteJobs(): List<RemoteJobApiModel>
}

object RetrofitClient {
    private const val BASE_URL = "https://my-json-server.typicode.com/your-repo/stub/"
    val api: JobApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(JobApi::class.java)
    }
}