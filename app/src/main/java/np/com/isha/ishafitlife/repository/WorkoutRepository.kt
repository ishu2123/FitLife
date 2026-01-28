package np.com.isha.ishafitlife.repository

import np.com.isha.ishafitlife.DataManager
import np.com.isha.ishafitlife.models.Workout

// This class is kept for compatibility but forwards calls to DataManager
class WorkoutRepository(private val ignored: Any? = null) {

    val allWorkouts: List<Workout>
        get() = DataManager.getAllWorkouts()

    suspend fun insert(workout: Workout): Long {
        DataManager.addWorkout(workout)
        return workout.id.toLong()
    }

    suspend fun update(workout: Workout) {
        // DataManager doesn't support update in this simple version
    }

    suspend fun delete(workout: Workout) {
        DataManager.deleteWorkout(workout.id)
    }

    suspend fun deleteAll() {
        // Not implemented in DataManager
    }

    suspend fun getWorkoutCount(): Int {
        return DataManager.getAllWorkouts().size
    }

    suspend fun getCompletedWorkoutCount(): Int {
        return DataManager.getAllWorkouts().count { it.isCompleted }
    }
}