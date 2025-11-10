package com.example.task_4.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface EpisodeDao {
    @Query("SELECT * FROM episodes ORDER BY id ASC")
    fun getAllFlow(): Flow<List<EpisodeEntity>>

    @Insert(onConflict = OnConflictStrategy.Companion.REPLACE)
    suspend fun insertAll(items: List<EpisodeEntity>)

    @Query("SELECT COUNT(*) FROM episodes")
    suspend fun count(): Int

    @Query("DELETE FROM episodes")
    suspend fun clearAll()
}