package np.com.isha.ishafitlife.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import np.com.isha.ishafitlife.DataManager
import np.com.isha.ishafitlife.SharedPrefManager
import np.com.isha.ishafitlife.activities.CreateWorkoutActivity
import np.com.isha.ishafitlife.adapters.WorkoutAdapter
import np.com.isha.ishafitlife.databinding.FragmentHomeBinding
import np.com.isha.ishafitlife.models.Workout

class HomeFragment : Fragment() {

    private lateinit var binding: FragmentHomeBinding
    private lateinit var workoutAdapter: WorkoutAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupWelcomeMessage()
        setupRecyclerView()
        setupClickListeners()
        loadWorkoutData()
    }

    private fun setupWelcomeMessage() {
        val userEmail = SharedPrefManager.getInstance(requireContext()).getUserEmail()
        val name = userEmail?.substringBefore("@")?.replace(".", " ")?.split(" ")
            ?.joinToString(" ") { it.capitalize() } ?: "User"
        
        binding.tvUserName.text = name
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
                // Handle completion if needed, for now just reload to refresh stats
                loadWorkoutData()
            }
        )

        binding.rvWorkouts.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = workoutAdapter
        }
    }

    private fun setupClickListeners() {
        binding.fabCreateWorkout.setOnClickListener {
            startActivity(Intent(requireContext(), CreateWorkoutActivity::class.java))
        }

        binding.btnGenerateChecklist.setOnClickListener {
            generateChecklist()
        }

        binding.btnDelegate.setOnClickListener {
            delegateWorkout()
        }
    }

    private fun loadWorkoutData() {
        val workouts = DataManager.getAllWorkouts()
        workoutAdapter.submitList(workouts)

        updateStats(workouts)
    }

    private fun updateStats(workouts: List<Workout>) {
        val totalWorkouts = workouts.size
        val completedWorkouts = workouts.count { it.isCompleted }
        val completionRate = if (totalWorkouts > 0) {
            (completedWorkouts * 100) / totalWorkouts
        } else 0

        binding.tvTotalWorkouts.text = totalWorkouts.toString()
        binding.tvCompletedWorkouts.text = completedWorkouts.toString()
        binding.tvCompletionRate.text = "$completionRate%"
    }

    private fun showWorkoutDetails(workout: Workout) {
        android.app.AlertDialog.Builder(requireContext())
            .setTitle(workout.name)
            .setMessage("${workout.description}\n\nDuration: ${workout.duration} min\nDifficulty: ${workout.difficulty}")
            .setPositiveButton("OK", null)
            .show()
    }

    private fun deleteWorkout(workout: Workout) {
        android.app.AlertDialog.Builder(requireContext())
            .setTitle("Delete Workout")
            .setMessage("Are you sure you want to delete ${workout.name}?")
            .setPositiveButton("Delete") { _, _ ->
                DataManager.deleteWorkout(workout.id)
                loadWorkoutData()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun editWorkout(workout: Workout) {
        android.widget.Toast.makeText(requireContext(), "Edit feature coming soon!", android.widget.Toast.LENGTH_SHORT).show()
    }

    private fun generateChecklist() {
        val workouts = DataManager.getAllWorkouts()
        val equipment = workouts.flatMap { it.equipment }.distinct()

        val checklist = StringBuilder()
        checklist.append("FITLIFE WORKOUT CHECKLIST\n\n")
        checklist.append("Required Equipment:\n")
        equipment.forEach {
            checklist.append("• $it\n")
        }

        android.app.AlertDialog.Builder(requireContext())
            .setTitle("Workout Checklist")
            .setMessage(checklist.toString())
            .setPositiveButton("OK", null)
            .show()
    }

    private fun delegateWorkout() {
        android.app.AlertDialog.Builder(requireContext())
            .setTitle("Delegate Workout")
            .setMessage("This feature will send workout details via SMS")
            .setPositiveButton("Send SMS") { _, _ ->
                sendSMSDelegation()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun sendSMSDelegation() {
        val workouts = DataManager.getAllWorkouts()
        val equipment = workouts.flatMap { it.equipment }.distinct()

        val message = "FitLife Workout Checklist:\n\n" +
                "Equipment needed:\n" +
                equipment.joinToString("\n") { "• $it" } +
                "\n\nTotal workouts: ${workouts.size}"

        val intent = Intent(Intent.ACTION_SENDTO)
        intent.data = android.net.Uri.parse("smsto:")
        intent.putExtra("sms_body", message)

        try {
            startActivity(intent)
        } catch (e: Exception) {
            android.widget.Toast.makeText(requireContext(), "SMS app not found", android.widget.Toast.LENGTH_SHORT).show()
        }
    }
}