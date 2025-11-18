package com.example.academia.data.local.dao

import androidx.room.*
import com.example.academia.data.local.entities.ExerciseEntity
import kotlinx.coroutines.flow.Flow

// Usado: insert(exercise: ExerciseEntity): Long
// Insere o exercício na tabela exercises e devolve o novo id.
// Esse id é usado logo depois para montar a junção com o treino.

@Dao
interface ExerciseDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(exercise: ExerciseEntity): Long

    @Query("SELECT * FROM exercises ORDER BY name")
    fun getAll(): Flow<List<ExerciseEntity>>

    @Query("SELECT * FROM exercises WHERE muscleGroup = :group ORDER BY name")
    fun getByGroup(group: String): Flow<List<ExerciseEntity>>

    @Delete
    suspend fun delete(exercise: ExerciseEntity)
}
