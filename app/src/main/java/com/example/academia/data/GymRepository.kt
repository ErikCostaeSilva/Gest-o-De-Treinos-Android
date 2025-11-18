package com.example.academia.data

import android.content.Context
import com.example.academia.data.local.AppDatabase
import com.example.academia.data.local.entities.*
import com.example.academia.data.remote.ExerciseApiClient
import com.example.academia.data.remote.RemoteExerciseDto
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

// Camada que orquestra UI - Room (DB) - API
class GymRepository(context: Context) {

    // Instâncias do banco e dos DAOs
    private val db = AppDatabase.getInstance(context)
    private val exerciseDao = db.exerciseDao()
    private val workoutDao = db.workoutDao()
    private val sessionDao = db.workoutSessionDao()

    // Streams reativos (Flow) expostos para UI (listar tudo)
    val allExercises = exerciseDao.getAll()
    val allWorkouts = workoutDao.getAllWorkouts()
    val totalSessions = sessionDao.getTotalSessions()

    // Cria um treino e retorna o id gerado
    suspend fun createWorkout(name: String, dayOfWeek: String): Long {
        return workoutDao.insertWorkout(
            WorkoutEntity(name = name, dayOfWeek = dayOfWeek)
        )
    }

    // Insere exercício e cria relação N:N com o treino
    suspend fun addExerciseToWorkout(
        workoutId: Long,
        exercise: ExerciseEntity
    ) {
        val id = exerciseDao.insert(exercise) // retorna id do exercício
        workoutDao.insertCrossRef(
            WorkoutExerciseCrossRef(
                workoutId = workoutId,
                exerciseId = id
            )
        )
    }

    // Pega um treino existente ou cria o "padrão" e retorna o id
    suspend fun getOrCreateDefaultWorkout(): Long {
        val existingId = workoutDao.getAnyWorkoutId()
        if (existingId != null) return existingId

        return workoutDao.insertWorkout(
            WorkoutEntity(
                name = "Meu Treino",
                dayOfWeek = "Geral"
            )
        )
    }

    // Lista exercícios pertencentes a um treino
    suspend fun getExercisesForWorkout(workoutId: Long): List<ExerciseEntity> {
        val workoutWithExercises = workoutDao.getWorkoutWithExercises(workoutId)
        return workoutWithExercises?.exercises ?: emptyList()
    }

    // Converte um item da API em ExerciseEntity e associa ao treino
    suspend fun addApiExerciseToWorkout(workoutId: Long, dto: RemoteExerciseDto) {
        val entity = ExerciseEntity(
            name = dto.name,
            muscleGroup = dto.bodyPart ?: dto.target ?: "Geral",
            series = 3,
            reps = 10,
            weight = null,
            restSeconds = 60,
            notes = "Importado da API (${dto.equipment ?: "livre"})"
        )
        val id = exerciseDao.insert(entity)
        workoutDao.insertCrossRef(
            WorkoutExerciseCrossRef(
                workoutId = workoutId,
                exerciseId = id
            )
        )
    }

    // Registra uma sessão concluída do treino (histórico)
    suspend fun completeWorkout(workoutId: Long, duration: Int?, notes: String?) {
        sessionDao.insert(
            WorkoutSessionEntity(
                workoutId = workoutId,
                date = java.time.LocalDate.now().toString(),
                durationMinutes = duration,
                notes = notes
            )
        )
    }

    // Busca todos os exercícios da API
    suspend fun fetchAllRemoteExercises(): List<RemoteExerciseDto> =
        withContext(Dispatchers.IO) {
            ExerciseApiClient.service.getAllExercises()
        }
}
