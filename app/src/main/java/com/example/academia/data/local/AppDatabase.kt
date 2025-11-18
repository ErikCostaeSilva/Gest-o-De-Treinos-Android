package com.example.academia.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.academia.data.local.dao.ExerciseDao
import com.example.academia.data.local.dao.WorkoutDao
import com.example.academia.data.local.dao.WorkoutSessionDao
import com.example.academia.data.local.entities.*

// Define o banco de dados principal do app usando Room
@Database(
    entities = [
        ExerciseEntity::class,          // Tabela de exercícios
        WorkoutEntity::class,           // Tabela de treinos
        WorkoutExerciseCrossRef::class, // Tabela de relação treino-exercício
        WorkoutSessionEntity::class     // Tabela de sessões concluídas (Não utilizado)
    ],
    version = 1,            // Versão atual do banco
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    // DAOs: interfaces que permitem acessar as tabelas
    abstract fun exerciseDao(): ExerciseDao
    abstract fun workoutDao(): WorkoutDao
    abstract fun workoutSessionDao(): WorkoutSessionDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null  // Guarda a instância única

        // Retorna a instância do banco (cria se ainda não existir)
        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,   // Usa contexto da aplicação
                    AppDatabase::class.java,      // Classe do banco
                    "gymplanner.db"               // Nome do arquivo do banco
                ).build().also { INSTANCE = it }   // Cria e guarda a instância
            }
        }
    }
}
