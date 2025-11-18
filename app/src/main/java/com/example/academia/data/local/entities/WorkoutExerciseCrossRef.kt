package com.example.academia.data.local.entities

import androidx.room.Entity
//Ligar um treino a vários exercícios (e vice-versa)

@Entity(
    tableName = "workout_exercise_cross_ref",
    primaryKeys = ["workoutId", "exerciseId"]
)
data class WorkoutExerciseCrossRef(
    val workoutId: Long,
    val exerciseId: Long
)
//Dentro de repository.addExerciseToWorkout(...)
// Depois de inserir o exercício, o repo cria um CrossRef(workoutId, exerciseId)
// para associar o exercício ao treino.