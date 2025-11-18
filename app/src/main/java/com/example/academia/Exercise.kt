package com.example.academia

import org.json.JSONObject

data class Exercise(
    val name: String,
    val series: Int,
    val reps: Int
) {
    fun toJson(): JSONObject = JSONObject().apply {
        put("name", name)
        put("series", series)
        put("reps", reps)
    }

    override fun toString(): String {
        return "$name — ${series}x$reps"
    }

    companion object {
        fun fromJson(obj: JSONObject): Exercise {
            return Exercise(
                name = obj.optString("name"),
                series = obj.optInt("series"),
                reps = obj.optInt("reps")
            )
        }
    }
}
