package com.example.academia.data.local.dao

import androidx.room.*
import com.example.academia.data.local.entities.WorkoutSessionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface WorkoutSessionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(session: WorkoutSessionEntity): Long

    @Query("SELECT COUNT(*) FROM workout_sessions")
    fun getTotalSessions(): Flow<Int>

    @Query("SELECT * FROM workout_sessions ORDER BY date DESC LIMIT 10")
    fun getLastSessions(): Flow<List<WorkoutSessionEntity>>
}
