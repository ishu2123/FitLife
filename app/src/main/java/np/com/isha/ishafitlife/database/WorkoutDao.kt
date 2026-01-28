package np.com.isha.ishafitlife.database

import np.com.isha.ishafitlife.models.WorkoutEntity

// Converted to interface without Room annotations
interface WorkoutDao {
    fun getAllWorkouts(): List<WorkoutEntity>
    fun insert(workout: WorkoutEntity): Long
    fun update(workout: WorkoutEntity)
    fun delete(workout: WorkoutEntity)
    fun deleteAll()
    fun getWorkoutCount(): Int
    fun getCompletedWorkoutCount(): Int
}