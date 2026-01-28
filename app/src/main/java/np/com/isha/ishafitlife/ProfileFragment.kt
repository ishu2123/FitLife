package np.com.isha.ishafitlife.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import np.com.isha.ishafitlife.DataManager
import np.com.isha.ishafitlife.LoginActivity
import np.com.isha.ishafitlife.R
import np.com.isha.ishafitlife.SharedPrefManager
import np.com.isha.ishafitlife.databinding.FragmentProfileBinding
import np.com.isha.ishafitlife.models.Workout

class ProfileFragment : Fragment() {

    private lateinit var binding: FragmentProfileBinding

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        loadUserData()
        setupClickListeners()
        loadStats()
    }

    private fun loadUserData() {
        val userEmail = SharedPrefManager.getInstance(requireContext()).getUserEmail()
        binding.tvEmail.text = userEmail ?: "user@example.com"

        // Extract name from email
        val name = userEmail?.substringBefore("@")?.replace(".", " ")?.capitalize()
        binding.tvName.text = name ?: "Fitness User"
    }

    private fun loadStats() {
        val workouts = DataManager.getAllWorkouts()
        val totalWorkouts = workouts.size
        val completedWorkouts = workouts.count { it.isCompleted }
        val completionRate = if (totalWorkouts > 0) {
            (completedWorkouts * 100) / totalWorkouts
        } else 0

        // Assuming your profile layout has these TextViews
        // If not, you need to add them or update the existing ones
        // For now, I'll update the existing stats TextView
        binding.tvWorkoutCount.text = totalWorkouts.toString()
        binding.tvCompletedCount.text = completedWorkouts.toString()
        binding.tvCompletionCount.text = "$completionRate%"
    }

    private fun setupClickListeners() {
        binding.btnLogout.setOnClickListener {
            logoutUser()
        }

        binding.btnSettings.setOnClickListener {
            showSettings()
        }

        binding.btnHelp.setOnClickListener {
            showHelp()
        }
    }

    private fun logoutUser() {
        android.app.AlertDialog.Builder(requireContext())
            .setTitle("Logout")
            .setMessage("Are you sure you want to logout?")
            .setPositiveButton("Logout") { _, _ ->
                SharedPrefManager.getInstance(requireContext()).logout()
                startActivity(Intent(requireContext(), LoginActivity::class.java))
                requireActivity().finish()
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showSettings() {
        android.app.AlertDialog.Builder(requireContext())
            .setTitle("Settings")
            .setMessage("Settings options:\n\n• Notification Settings\n• Privacy Settings\n• App Theme\n• Data & Storage")
            .setPositiveButton("OK", null)
            .show()
    }

    private fun showHelp() {
        android.app.AlertDialog.Builder(requireContext())
            .setTitle("Help & Support")
            .setMessage("FitLife Help Center\n\nNeed assistance?\nEmail: support@fitlife.com")
            .setPositiveButton("OK", null)
            .show()
    }
}