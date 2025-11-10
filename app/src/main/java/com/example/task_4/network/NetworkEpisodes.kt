package com.example.task_4.network

import io.ktor.client.call.body
import io.ktor.client.request.get

object NetworkEpisodes {
    private const val BASE = "https://rickandmortyapi.com/api"

    suspend fun fetchEpisodesPage(page: Int = 1): EpisodeResponse {
        val url = "$BASE/episode?page=$page"
        return NetworkClient.client.get(url).body()
    }
}