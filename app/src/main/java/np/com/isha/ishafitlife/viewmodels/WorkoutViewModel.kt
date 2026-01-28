package np.com.isha.ishafitlife.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import np.com.isha.ishafitlife.DataManager
import np.com.isha.ishafitlife.models.Workout

class WorkoutViewModel : ViewModel() {

    private val _workouts = MutableLiveData<List<Workout>>()
    val workouts: LiveData<List<Workout>> = _workouts

    init {
        loadWorkouts()
    }

    private fun loadWorkouts() {
        _workouts.value = DataManager.getAllWorkouts()
    }

    fun addWorkout(workout: Workout, onComplete: (Long) -> Unit) {
        DataManager.addWorkout(workout)
        onComplete(workout.id.toLong())
        loadWorkouts()
    }

    fun deleteWorkout(workout: Workout) {
        DataManager.deleteWorkout(workout.id)
        loadWorkouts()
    }

    fun updateWorkout(workout: Workout) {
        DataManager.updateWorkout(workout)
        loadWorkouts()
    }
}