package com.example.academia.data

import android.content.Context
import androidx.core.content.edit

// Classe para salvar e ler preferências simples do usuário (Usa Shared Preference)
class UserPreferences(context: Context) {

    // Cria ou acessa o arquivo de preferências "user_prefs"
    private val prefs = context.getSharedPreferences("user_prefs", Context.MODE_PRIVATE)

    // Nome do usuário (padrão: "Atleta")
    var userName: String
        get() = prefs.getString("user_name", "Atleta") ?: "Atleta"
        set(value) = prefs.edit { putString("user_name", value) }

    // Objetivo do treino (padrão: "Hipertrofia")
    var goal: String
        get() = prefs.getString("goal", "Hipertrofia") ?: "Hipertrofia"
        set(value) = prefs.edit { putString("goal", value) }

    // Meta semanal de treinos (padrão: 4)
    var weeklyTarget: Int
        get() = prefs.getInt("weekly_target", 4)
        set(value) = prefs.edit { putInt("weekly_target", value) }
}
