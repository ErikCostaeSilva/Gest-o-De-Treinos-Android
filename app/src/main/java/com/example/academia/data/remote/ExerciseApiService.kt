package com.example.academia.data.remote

import retrofit2.http.GET

// endpoint GET /exercises da ExerciseDB (RapidAPI)

interface ExerciseApiService {
    @GET("exercises")
    suspend fun getAllExercises(): List<RemoteExerciseDto>
}
