package com.example.academia.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.academia.R
import com.example.academia.ui.WorkoutActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Criar uma lista imutável contendo pares
        //Cada par "Conecta" um botão do Layout XML a uma string que descreve o Tipo de treino
        val buttons = listOf(
            Pair(R.id.btnPeito, "Treino de Peito"),
            Pair(R.id.btnCostas, "Treino de Costas"),
            Pair(R.id.btnBracos, "Treino de Braços"),
            Pair(R.id.btnPernas, "Treino de Pernas"),
            Pair(R.id.btnOmbros, "Treino de Ombros"),
            Pair(R.id.btnAbdomen, "Treino de Abdômen")
        )

        // Um loop for-each que percorre cada elemento da lista buttons
        // A cada iteração, b contém um Pair
        // b.first → ID do botão (R.id.btnPeito)
        // b.second → nome do treino (“Treino de Peito”)
        for (b in buttons) {
            findViewById<Button>(b.first).setOnClickListener {
                //Cria um intent para abrir a tela WorkoutActivity
                val intent = Intent(this, WorkoutActivity::class.java)
                //Anexa uma informação Extra a nova tela Chave/valor com o nome do Treino
                intent.putExtra("titulo", b.second)
                //Abre a tela Workout activity
                startActivity(intent)
            }
        }
    }
}