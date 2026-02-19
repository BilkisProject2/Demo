package com.example.demo.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.demo.Data.Task
import com.example.demo.databinding.ItemTaskBinding

class TaskAdapter(
    private val onCheck: (Task) -> Unit,
    private val onClick: (Task) -> Unit
) : RecyclerView.Adapter<TaskAdapter.TaskViewHolder>() {

    private var tasks: List<Task> = emptyList()

    fun submitList(list: List<Task>) {
        tasks = list
        notifyDataSetChanged()
    }

    inner class TaskViewHolder(val binding: ItemTaskBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = ItemTaskBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TaskViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        val task = tasks[position]

        holder.binding.title.text = task.title
        holder.binding.description.text = task.description
        holder.binding.checkbox.isChecked = task.isCompleted

        holder.binding.checkbox.setOnCheckedChangeListener { _, _ ->
            onCheck(task.copy(isCompleted = !task.isCompleted))
        }

        holder.itemView.setOnClickListener {
            onClick(task)
        }
    }

    override fun getItemCount(): Int = tasks.size
}