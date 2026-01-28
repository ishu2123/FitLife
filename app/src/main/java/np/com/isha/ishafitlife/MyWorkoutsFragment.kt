package np.com.isha.ishafitlife.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import np.com.isha.ishafitlife.DataManager
import np.com.isha.ishafitlife.activities.CreateWorkoutActivity
import np.com.isha.ishafitlife.adapters.WorkoutAdapter
import np.com.isha.ishafitlife.databinding.FragmentMyWorkoutsBinding
import np.com.isha.ishafitlife.utilities.ItemTouchHelperCallback
import np.com.isha.ishafitlife.utilities.ShakeDetector

class MyWorkoutsFragment : Fragment() {

    private lateinit var binding: FragmentMyWorkoutsBinding
    private lateinit var workoutAdapter: WorkoutAdapter
    private lateinit var shakeDetector: ShakeDetector

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentMyWorkoutsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupClickListeners()
        setupShakeDetector()
        loadWorkouts()
    }

    private fun setupRecyclerView() {
        workoutAdapter = WorkoutAdapter(
            onItemClick = { workout ->
                showWorkoutDetails(workout)
            },
            onDeleteClick = { workout ->
                deleteWorkout(workout)
            },
            onEditClick = { workout ->
                editWorkout(workout)
            },
            onCompleteClick = { workout ->
                markWorkoutAsCompleted(workout)
            }
        )

        binding.rvWorkouts.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = workoutAdapter
        }

        // Attach Swipe Gestures
        val callback = ItemTouchHelperCallback(workoutAdapter)
        val itemTouchHelper = ItemTouchHelper(callback)
        itemTouchHelper.attachToRecyclerView(binding.rvWorkouts)
    }

    private fun setupShakeDetector() {
        shakeDetector = ShakeDetector(requireContext()) {
            markAllAsNotCompleted()
        }
    }

    private fun setupClickListeners() {
        binding.fabAddWorkout.setOnClickListener {
            startActivity(Intent(requireContext(), CreateWorkoutActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        shakeDetector.start()
        // Reload in case we came back from CreateWorkoutActivity (edit)
        loadWorkouts()
    }

    override fun onPause() {
        super.onPause()
        shakeDetector.stop()
    }

    private fun loadWorkouts() {
        val workouts = DataManager.getAllWorkouts()
        workoutAdapter.submitList(workouts)

        if (workouts.isEmpty()) {
            binding.tvEmpty.visibility = View.VISIBLE
            binding.rvWorkouts.visibility = View.GONE
        } else {
            binding.tvEmpty.visibility = View.GONE
            binding.rvWorkouts.visibility = View.VISIBLE
        }
    }

    private fun markWorkoutAsCompleted(workout: np.com.isha.ishafitlife.models.Workout) {
        val updatedWorkout = workout.copy(isCompleted = true)
        DataManager.updateWorkout(updatedWorkout)
        loadWorkouts()
        android.widget.Toast.makeText(requireContext(), "${workout.name} completed!", android.widget.Toast.LENGTH_SHORT).show()
    }

    private fun markAllAsNotCompleted() {
        // Shake action: mark all as NOT completed instead of deleting
        DataManager.markAllAsNotCompleted()
        loadWorkouts()
        android.widget.Toast.makeText(requireContext(), "Workouts reset to pending!", android.widget.Toast.LENGTH_SHORT).show()
    }

    private fun showWorkoutDetails(workout: np.com.isha.ishafitlife.models.Workout) {
        val exercises = workout.exercises.joinToString("\n") {
            "• ${it.name}: ${it.sets} sets × ${it.reps} reps"
        }

        android.app.AlertDialog.Builder(requireContext())
            .setTitle(workout.name)
            .setMessage(
                "${workout.description}\n\n" +
                        "Duration: ${workout.duration} min\n" +
                        "Difficulty: ${workout.difficulty}\n\n" +
                        "Exercises:\n$exercises"
            )
            .setPositiveButton("OK", null)
            .show()
    }

    private fun deleteWorkout(workout: np.com.isha.ishafitlife.models.Workout) {
        DataManager.deleteWorkout(workout.id)
        loadWorkouts()
        android.widget.Toast.makeText(requireContext(), "${workout.name} deleted", android.widget.Toast.LENGTH_SHORT).show()
    }

    private fun editWorkout(workout: np.com.isha.ishafitlife.models.Workout) {
        val intent = Intent(requireContext(), CreateWorkoutActivity::class.java)
        intent.putExtra("workout", workout)
        startActivity(intent)
    }
}