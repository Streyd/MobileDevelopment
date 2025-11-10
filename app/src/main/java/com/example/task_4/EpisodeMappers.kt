package com.example.task_4.data

import com.example.task_4.network.Episode


fun EpisodeEntity.toEpisode(): Episode =
    Episode(
        id = id,
        name = name,
        airDate = airDate,
        episode = episodeCode,
        characters = characters,
        url = url,
        created = created
    )


fun Episode.toEntity(): EpisodeEntity =
    EpisodeEntity(
        id = id,
        name = name,
        airDate = airDate,
        episodeCode = episode,
        characters = characters,
        url = url,
        created = created
    )
