package com.example.academia.ui

// Tela que mostra os exercicios de um treino e permite adicionar novos Exercicios

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.academia.R
import com.example.academia.data.GymRepository
import kotlinx.coroutines.launch

class WorkoutActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var adapter: ArrayAdapter<String>
    private lateinit var repository: GymRepository
    private var workoutId: Long = -1L

    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_Academia)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_workout)

        //Instância o repositório (Acesso a Room)
        repository = GymRepository(this)
        //Pega referencia do ListView do layout
        listView = findViewById(R.id.listExercises)

        // Utiliza-se o SharedPreferences para lembrar qual treino o usuário estava vendo da ultima vez
        val prefs = getSharedPreferences("gym_prefs", Context.MODE_PRIVATE)
        //Se não tiver nenhum valor salvo retorna um inválido
        workoutId = prefs.getLong("last_workout_id", -1L)

        lifecycleScope.launch {
            // Se não tiver nenhum salvo, cria um novo
            if (workoutId == -1L) {
                //Se não havia treino salvo chama o repositório para recuperar um treino padrão
                workoutId = repository.getOrCreateDefaultWorkout()
                prefs.edit().putLong("last_workout_id", workoutId).apply()
            }

            loadExercises()
        }

        findViewById<Button>(R.id.btnAdicionar).setOnClickListener {
            //Abre a tela "Adicionar exercicios e manda o workout_id como referência Treino -> Exercicio"
            val intent = Intent(this, AddExerciseActivity::class.java)
            intent.putExtra("workout_id", workoutId)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnVoltar).setOnClickListener {
            //Fecha a tela atual e volta para anterior "Main activity"
            finish()
        }
    }

    //Depois de salvar um exercicio recarrega a lista automaticamente
    override fun onResume() {
        super.onResume()
        loadExercises()
    }

    private fun loadExercises() {
        lifecycleScope.launch {
            try {
                // Pede ao repositório a lista de exercícios do treino (Consulta ao Room)
                val exercises = repository.getExercisesForWorkout(workoutId)

                // Cria uma lista de strings formatadas com nome, séries e repetições
                // Exemplo: "Supino Inclinado — 4x12"
                val dataStrings = exercises.map { e ->
                    buildString {
                        append(e.name)
                        if ((e.series ?: 0) > 0 && (e.reps ?: 0) > 0) {
                            append(" — ${e.series}x${e.reps}")
                        }
                        e.restSeconds?.let { rs ->
                            if (rs > 0) append(" · ${rs}s")
                        }
                        e.weight?.let { w ->
                            append(" · ${w}kg")
                        }
                    }
                }

                // Para cada string em dataStrings, o adapter infla item_exercise.xml, encontra o tvItem e coloca o texto lá.
                adapter = ArrayAdapter(
                    this@WorkoutActivity,
                    R.layout.item_exercise,
                    R.id.tvItem,
                    dataStrings
                )

                // Isso diz ao ListView: “use esse adapter como fonte de dados e de views”.
                listView.adapter = adapter

            } catch (e: Exception) {
                // Imprime o erro no Logcat para identificação.
                e.printStackTrace()

                // Mostra um aviso rápido na tela para o usuário
                Toast.makeText(
                    this@WorkoutActivity,
                    "Error loading exercises",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

}
