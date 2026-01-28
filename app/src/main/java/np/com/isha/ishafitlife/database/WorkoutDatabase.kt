package np.com.isha.ishafitlife.database

import android.content.Context

// Removed Room database implementation to resolve build errors
// Since we reverted to in-memory DataManager, this class is just a placeholder or helper now
abstract class WorkoutDatabase {
    abstract fun workoutDao(): WorkoutDao

    companion object {
        @Volatile
        private var INSTANCE: WorkoutDatabase? = null

        // This method is no longer functional as a Room database builder
        // but kept to satisfy any remaining references if any.
        // Ideally should be removed but user asked not to delete files.
        fun getDatabase(context: Context): WorkoutDatabase {
            throw UnsupportedOperationException("Database implementation removed. Use DataManager instead.")
        }
    }
}