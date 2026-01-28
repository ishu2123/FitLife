package np.com.isha.ishafitlife.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import np.com.isha.ishafitlife.databinding.ItemExerciseBinding
import np.com.isha.ishafitlife.models.Exercise

class ExerciseAdapter(
    private val onItemClick: (Exercise) -> Unit,
    private val onDeleteClick: (Int) -> Unit
) : RecyclerView.Adapter<ExerciseAdapter.ExerciseViewHolder>() {

    private var exercises = mutableListOf<Exercise>()

    inner class ExerciseViewHolder(private val binding: ItemExerciseBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(exercise: Exercise) {
            binding.apply {
                tvExerciseName.text = exercise.name
                tvSetsReps.text = "${exercise.sets} sets × ${exercise.reps} reps"
                tvEquipment.text = "Equipment: ${exercise.equipment}"
                tvInstructions.text = exercise.instructions

                // Click listeners
                root.setOnClickListener {
                    onItemClick(exercise)
                }

                btnDelete.setOnClickListener {
                    onDeleteClick(adapterPosition)
                }

                // Mark as complete
                cbComplete.setOnCheckedChangeListener(null)
                cbComplete.isChecked = exercise.isCompleted
                cbComplete.setOnCheckedChangeListener { _, isChecked ->
                    // Update exercise completion status
                    val updatedExercise = exercise.copy(isCompleted = isChecked)
                    updateItem(adapterPosition, updatedExercise)
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ExerciseViewHolder {
        val binding = ItemExerciseBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ExerciseViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ExerciseViewHolder, position: Int) {
        holder.bind(exercises[position])
    }

    override fun getItemCount(): Int = exercises.size

    fun submitList(newList: List<Exercise>) {
        exercises.clear()
        exercises.addAll(newList)
        notifyDataSetChanged()
    }

    fun updateItem(position: Int, exercise: Exercise) {
        if (position in 0 until exercises.size) {
            exercises[position] = exercise
            notifyItemChanged(position)
        }
    }
}