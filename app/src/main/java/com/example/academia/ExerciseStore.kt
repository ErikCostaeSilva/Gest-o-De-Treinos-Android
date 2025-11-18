package com.example.academia

import android.content.Context
import org.json.JSONArray

object ExerciseStore {
    private const val PREF = "gymcast_store"
    private const val KEY = "exercises"

    fun getAll(ctx: Context): MutableList<Exercise> {
        val prefs = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
        val raw = prefs.getString(KEY, "[]") ?: "[]"
        val arr = JSONArray(raw)
        val list = mutableListOf<Exercise>()
        for (i in 0 until arr.length()) {
            val obj = arr.getJSONObject(i)
            list.add(Exercise.fromJson(obj))
        }
        return list
    }

    fun add(ctx: Context, exercise: Exercise) {
        val prefs = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE)
        val list = getAll(ctx)
        list.add(exercise)
        val arr = JSONArray()
        list.forEach { arr.put(it.toJson()) }
        prefs.edit().putString(KEY, arr.toString()).apply()
    }
}
