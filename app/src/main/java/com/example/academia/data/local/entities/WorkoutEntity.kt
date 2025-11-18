package com.example.academia.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

//Representa um Treino
@Entity(tableName = "workouts")
data class WorkoutEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val dayOfWeek: String
)
