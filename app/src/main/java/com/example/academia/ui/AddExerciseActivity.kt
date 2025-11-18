package com.example.academia.ui

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.academia.R
import com.example.academia.data.GymRepository
import com.example.academia.data.local.entities.ExerciseEntity
import kotlinx.coroutines.launch

class AddExerciseActivity : AppCompatActivity() {

    private lateinit var repository: GymRepository

    private lateinit var inputExerciseName: AutoCompleteTextView
    private lateinit var inputSets: EditText
    private lateinit var inputReps: EditText
    private lateinit var btnSave: Button
    private lateinit var btnCancel: Button

    private var workoutId: Long = -1L

    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.Theme_Academia)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_exercise)

        repository = GymRepository(this)

        //Aqui ele pega o Id do treino enviado pela WorkoutActivity
        workoutId = intent.getLongExtra("workout_id", -1L)
        if (workoutId == -1L) {
            //Se não veio nada (-1L) mostra um aviso e fecha a tela.
            Toast.makeText(this, getString(R.string.invalid_workout), Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        //As variaveis então conectadas aos componentes visuais (Inputs e Botões)
        inputExerciseName = findViewById(R.id.etNomeExercicio)
        inputSets = findViewById(R.id.etSeries)
        inputReps = findViewById(R.id.etRepeticoes)
        btnSave = findViewById(R.id.btnSalvarExercicio)
        btnCancel = findViewById(R.id.btnCancelar)

        setupAutoCompleteFromApi()
        setupButtons()
    }

    private fun setupAutoCompleteFromApi() {
        //Responsável por buscar nomes reais de exercicios da API e dar sugestões automaticas no campo de nome
        lifecycleScope.launch {
            try {
                //Chama a API via retrofit
                val remoteList = repository.fetchAllRemoteExercises()

                //Limpa e organiza os nomes: Ordem alfabética
                val names = remoteList
                    .map { it.name.trim() }
                    .filter { it.isNotEmpty() }
                    .distinct()
                    .sorted()

                if (names.isEmpty()) return@launch

                //Liga a lista de nomes ao campo AutoCompleteTextView
                val adapter = ArrayAdapter(
                    this@AddExerciseActivity,
                    R.layout.item_dropdown_exercise,
                    names
                )

                inputExerciseName.setAdapter(adapter)
                inputExerciseName.threshold = 0

                //Espera um tempo para abrir o menu de sugestões
                inputExerciseName.postDelayed({
                    inputExerciseName.showDropDown()
                }, 400)

                // Reabre o menu se o usuário clicar no campo
                inputExerciseName.setOnClickListener {
                    inputExerciseName.showDropDown()
                }

            } catch (e: Exception) {
                //Mostra um aviso e imprime logcat
                e.printStackTrace()
                Toast.makeText(
                    this@AddExerciseActivity,
                    getString(R.string.api_error),
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun setupButtons() {
        btnSave.setOnClickListener {
            //Lê os valores digitados. Se séries/Reps não forem números, usa padrões (3x10)
            val name = inputExerciseName.text.toString().trim()
            val sets = inputSets.text.toString().toIntOrNull() ?: 3
            val reps = inputReps.text.toString().toIntOrNull() ?: 10

            // Se o nome estiver em branco, mostra alerta e não salva
            if (name.isEmpty()) {
                Toast.makeText(this, getString(R.string.enter_exercise_name), Toast.LENGTH_SHORT)
                    .show()
                return@setOnClickListener
            }

            lifecycleScope.launch {
                //Cria um objeto ExerciseEntity com as informações
                try {
                    val entity = ExerciseEntity(
                        name = name,
                        muscleGroup = "General",
                        series = sets,
                        reps = reps
                    )
                    //O repositório salva o exercício e cria a relação com o treino
                    repository.addExerciseToWorkout(workoutId, entity)

                    //Mostra “Exercício adicionado com sucesso” e finaliza
                    Toast.makeText(
                        this@AddExerciseActivity,
                        getString(R.string.exercise_added_success),
                        Toast.LENGTH_SHORT
                    ).show()
                    finish()

                } catch (e: Exception) {
                    e.printStackTrace()
                    Toast.makeText(
                        this@AddExerciseActivity,
                        getString(R.string.exercise_save_error),
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        btnCancel.setOnClickListener {
            finish()
        }
    }
}
