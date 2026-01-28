package np.com.isha.ishafitlife.models

data class WorkoutEntity(
    val id: Int = 0,
    val name: String,
    val description: String,
    val exercises: List<Exercise>,
    val equipment: List<String>,
    val duration: Int,
    val difficulty: String,
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
) {
    fun toWorkout(): Workout {
        return Workout(
            id = id,
            name = name,
            description = description,
            exercises = exercises,
            equipment = equipment,
            duration = duration,
            difficulty = difficulty,
            isCompleted = isCompleted,
            createdAt = createdAt
        )
    }

    companion object {
        fun fromWorkout(workout: Workout): WorkoutEntity {
            return WorkoutEntity(
                id = workout.id,
                name = workout.name,
                description = workout.description,
                exercises = workout.exercises,
                equipment = workout.equipment,
                duration = workout.duration,
                difficulty = workout.difficulty,
                isCompleted = workout.isCompleted,
                createdAt = workout.createdAt
            )
        }
    }
}