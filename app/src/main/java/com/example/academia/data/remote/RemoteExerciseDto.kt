package com.example.academia.data.remote

//Modelo do JSON vindo da API ExerciseDB (RapidAPI)
//Apenas precisamos do nome para o autocompletar

data class RemoteExerciseDto(
    val id: String?,
    val name: String,
    val bodyPart: String?,
    val target: String?,
    val equipment: String?,
    val gifUrl: String?
)
