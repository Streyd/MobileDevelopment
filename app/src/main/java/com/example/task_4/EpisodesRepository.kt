package com.example.task_4.repository

import com.example.task_4.data.EpisodeEntity
import com.example.task_4.data.toEntity
import com.example.task_4.network.NetworkEpisodes
import com.example.task_4.network.Episode
import com.example.task_4.data.EpisodeDao
import com.example.task_4.data.toEpisode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class EpisodesRepository(private val dao: EpisodeDao) {

    fun observeLocal(): Flow<List<Episode>> =
        dao.getAllFlow().map { list -> list.map { it.toEpisode() } }

    suspend fun refreshFromNetwork(page: Int = 1) {
        val resp = NetworkEpisodes.fetchEpisodesPage(page)
        val entities: List<EpisodeEntity> = resp.results.map { it.toEntity() }
        dao.insertAll(entities)
    }

    suspend fun isLocalEmpty(): Boolean = dao.count() == 0
}
