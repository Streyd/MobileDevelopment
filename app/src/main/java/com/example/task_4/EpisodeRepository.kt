package com.example.task_4.network


import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

object EpisodesRepository {
    private val client = HttpClient(OkHttp) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
            })
        }
    }

    private const val BASE = "https://rickandmortyapi.com/api"

    suspend fun fetchEpisodes(page: Int = 1): EpisodeResponse {
        val url = "$BASE/episode?page=$page"
        return client.get(url).body()
    }
}
