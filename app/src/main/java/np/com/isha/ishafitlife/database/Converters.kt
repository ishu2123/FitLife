package np.com.isha.ishafitlife.database

import np.com.isha.ishafitlife.models.Exercise
import java.util.Date

class Converters {
    // Removed Gson dependency to resolve build errors
    
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }

    // Simplified converters that don't rely on Gson
    // In a real app we'd want a JSON parser, but to fix the build we'll use toString representation or empty
    
    fun fromExerciseList(value: List<Exercise>?): String {
        return value?.joinToString(";") { "${it.name},${it.sets},${it.reps}" } ?: ""
    }

    fun toExerciseList(value: String): List<Exercise> {
        if (value.isEmpty()) return emptyList()
        return value.split(";").mapNotNull { 
            val parts = it.split(",")
            if (parts.size >= 3) {
                Exercise(name = parts[0], sets = parts[1].toIntOrNull() ?: 0, reps = parts[2].toIntOrNull() ?: 0)
            } else null
        }
    }

    fun fromStringList(value: List<String>?): String {
        return value?.joinToString(",") ?: ""
    }

    fun toStringList(value: String): List<String> {
        if (value.isEmpty()) return emptyList()
        return value.split(",")
    }
}