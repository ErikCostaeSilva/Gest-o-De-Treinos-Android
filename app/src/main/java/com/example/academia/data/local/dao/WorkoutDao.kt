package com.example.academia.data.local.dao

import androidx.room.*
import com.example.academia.data.local.entities.*
import kotlinx.coroutines.flow.Flow

//Cria o treino padrão quando não existe nenhum. insert(workout: WorkoutEntity): Long
//Cria a ligação treino-exercício na tabela de junção insertCrossRef(crossRef: WorkoutExerciseCrossRef)
//Vê se já existe algum treino para reaproveitar. getAnyWorkoutId(): Long?
//Traz o treino e sua lista de exercícios (join via tabela de junção). Alimenta a WorkoutActivity getWorkoutWithExercises(id: Long): WorkoutWithExercises
data class WorkoutWithExercises(
    @Embedded val workout: WorkoutEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "id",
        associateBy = Junction(
            value = WorkoutExerciseCrossRef::class,
            parentColumn = "workoutId",
            entityColumn = "exerciseId"
        )
    )
    val exercises: List<ExerciseEntity>
)

@Dao
interface WorkoutDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWorkout(workout: WorkoutEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCrossRef(crossRef: WorkoutExerciseCrossRef)

    @Transaction
    @Query("SELECT * FROM workouts")
    fun getAllWorkouts(): Flow<List<WorkoutWithExercises>>

    @Transaction
    @Query("SELECT * FROM workouts WHERE id = :id LIMIT 1")
    suspend fun getWorkoutWithExercises(id: Long): WorkoutWithExercises?

    @Query("SELECT id FROM workouts LIMIT 1")
    suspend fun getAnyWorkoutId(): Long?
}
