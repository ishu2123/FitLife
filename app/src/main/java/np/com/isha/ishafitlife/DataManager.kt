package np.com.isha.ishafitlife

import np.com.isha.ishafitlife.models.Exercise
import np.com.isha.ishafitlife.models.Workout

object DataManager {

    private val workouts = mutableListOf<Workout>()

    init {
        createSampleData()
    }

    private fun createSampleData() {
        // Sample Workout 1
        workouts.add(
            Workout(
                id = 1,
                name = "Morning Yoga Flow",
                description = "Gentle morning stretch routine",
                exercises = listOf(
                    Exercise(1, "Sun Salutations", 3, 10, "Start in mountain pose", "Yoga Mat"),
                    Exercise(2, "Downward Dog", 3, 30, "Hold for 30 seconds", "Yoga Mat")
                ),
                equipment = listOf("Yoga Mat"),
                duration = 20,
                difficulty = "Beginner",
                isCompleted = true
            )
        )

        // Sample Workout 2
        workouts.add(
            Workout(
                id = 2,
                name = "Full Body Strength Training",
                description = "Complete strength training",
                exercises = listOf(
                    Exercise(3, "Push Ups", 3, 15, "Keep body straight", "None"),
                    Exercise(4, "Squats", 3, 20, "Go parallel to ground", "None")
                ),
                equipment = listOf("None"),
                duration = 30,
                difficulty = "Intermediate",
                isCompleted = false
            )
        )

        // Sample Workout 3
        workouts.add(
            Workout(
                id = 3,
                name = "HIIT Cardio",
                description = "High intensity interval training",
                exercises = listOf(
                    Exercise(5, "Jumping Jacks", 4, 30, "Fast pace", "None"),
                    Exercise(6, "Burpees", 4, 10, "Full movement", "None")
                ),
                equipment = listOf("None"),
                duration = 25,
                difficulty = "Advanced",
                isCompleted = false
            )
        )
    }

    fun getAllWorkouts(): List<Workout> {
        return workouts
    }

    fun addWorkout(workout: Workout) {
        workouts.add(workout)
    }

    fun deleteWorkout(id: Int) {
        workouts.removeAll { it.id == id }
    }

    fun updateWorkout(workout: Workout) {
        val index = workouts.indexOfFirst { it.id == workout.id }
        if (index != -1) {
            workouts[index] = workout
        }
    }

    fun getWorkoutById(id: Int): Workout? {
        return workouts.find { it.id == id }
    }

    fun markAllAsNotCompleted() {
        workouts.replaceAll { it.copy(isCompleted = false) }
    }
}