package com.example.academia.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

// Representar cada exercício salvo no banco.
@Entity(tableName = "exercises")
data class ExerciseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0, //Id auto-gerado pelo Room
    val name: String,
    val muscleGroup: String,
    val series: Int,
    val reps: Int,
    val weight: Float? = null, // Upgrade
    val restSeconds: Int? = null, // Upgrade
    val notes: String? = null // Upgrade
)
