package np.com.isha.ishafitlife.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import np.com.isha.ishafitlife.databinding.ItemWorkoutBinding
import np.com.isha.ishafitlife.models.Workout

class WorkoutAdapter(
    private val onItemClick: (Workout) -> Unit,
    private val onDeleteClick: (Workout) -> Unit,
    private val onEditClick: (Workout) -> Unit,
    private val onCompleteClick: (Workout) -> Unit
) : RecyclerView.Adapter<WorkoutAdapter.WorkoutViewHolder>() {

    private var workouts = mutableListOf<Workout>()

    // Methods called by ItemTouchHelper
    fun onSwipeLeft(position: Int) {
        if (position in 0 until workouts.size) {
            onDeleteClick(workouts[position])
            // We notify item changed in case the delete is cancelled or handled elsewhere
            // But usually the fragment will reload the list
            notifyItemChanged(position) 
        }
    }

    fun onSwipeRight(position: Int) {
        if (position in 0 until workouts.size) {
            // Mark as complete
            val workout = workouts[position]
            val updatedWorkout = workout.copy(isCompleted = true)
            onCompleteClick(updatedWorkout)
            notifyItemChanged(position)
        }
    }

    inner class WorkoutViewHolder(private val binding: ItemWorkoutBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(workout: Workout) {
            binding.apply {
                tvWorkoutName.text = workout.name
                tvWorkoutDescription.text = workout.description
                tvDuration.text = "${workout.duration} min"
                tvDifficulty.text = workout.difficulty

                // Equipment chips
                chipGroupEquipment.removeAllViews()
                workout.equipment.take(3).forEach { equipment ->
                    android.widget.TextView(itemView.context).apply {
                        text = "• $equipment"
                        setTextColor(itemView.context.getColor(android.R.color.black))
                        textSize = 12f
                        chipGroupEquipment.addView(this)
                    }
                }

                if (workout.equipment.size > 3) {
                    android.widget.TextView(itemView.context).apply {
                        text = "+${workout.equipment.size - 3} more"
                        setTextColor(itemView.context.getColor(android.R.color.holo_red_dark))
                        textSize = 12f
                        chipGroupEquipment.addView(this)
                    }
                }

                // Status
                if (workout.isCompleted) {
                    tvStatus.text = "Completed"
                    tvStatus.setTextColor(itemView.context.getColor(android.R.color.holo_green_dark))
                    cardWorkout.strokeColor = itemView.context.getColor(android.R.color.holo_green_dark)
                } else {
                    tvStatus.text = "Pending"
                    tvStatus.setTextColor(itemView.context.getColor(android.R.color.holo_orange_dark))
                    cardWorkout.strokeColor = itemView.context.getColor(android.R.color.holo_orange_dark)
                }

                // Click listeners
                cardWorkout.setOnClickListener {
                    onItemClick(workout)
                }

                btnDelete.setOnClickListener {
                    onDeleteClick(workout)
                }

                btnEdit.setOnClickListener {
                    onEditClick(workout)
                }

                // Mark as complete
                cbComplete.setOnCheckedChangeListener(null)
                cbComplete.isChecked = workout.isCompleted
                cbComplete.setOnCheckedChangeListener { _, isChecked ->
                    val updatedWorkout = workout.copy(isCompleted = isChecked)
                    onCompleteClick(updatedWorkout)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WorkoutViewHolder {
        val binding = ItemWorkoutBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return WorkoutViewHolder(binding)
    }

    override fun onBindViewHolder(holder: WorkoutViewHolder, position: Int) {
        holder.bind(workouts[position])
    }

    override fun getItemCount(): Int = workouts.size

    fun submitList(newList: List<Workout>) {
        workouts.clear()
        workouts.addAll(newList)
        notifyDataSetChanged()
    }

    fun addItem(workout: Workout) {
        workouts.add(workout)
        notifyItemInserted(workouts.size - 1)
    }

    fun updateItem(position: Int, workout: Workout) {
        if (position in 0 until workouts.size) {
            workouts[position] = workout
            notifyItemChanged(position)
        }
    }

    fun removeItem(position: Int) {
        if (position in 0 until workouts.size) {
            workouts.removeAt(position)
            notifyItemRemoved(position)
        }
    }

    fun getItem(position: Int): Workout {
        return workouts[position]
    }
}