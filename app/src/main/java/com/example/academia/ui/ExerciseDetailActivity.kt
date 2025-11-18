package com.example.academia.ui

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.academia.R

class ExerciseDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercise_detail)

        val tvTitulo = findViewById<TextView>(R.id.tvTituloExercicio)
        val btnIniciar = findViewById<Button>(R.id.btnIniciar)
        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        tvTitulo.text = "Supino Reto"

        btnIniciar.setOnClickListener {
        }

        btnVoltar.setOnClickListener { finish() }
    }
}