package com.example.demo.Activitys

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.demo.Data.Task
import com.example.demo.R
import com.example.demo.ViewModel.TaskViewModel
import com.example.demo.databinding.ActivityTaskDetailBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TaskDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTaskDetailBinding
    private val viewModel: TaskViewModel by viewModels()
    private var task: Task? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTaskDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        task = intent.getSerializableExtra("task") as? Task

        task?.let {
            binding.titleEdit.setText(it.title)
            binding.descEdit.setText(it.description)
        }

        binding.saveBtn.setOnClickListener {
            val title = binding.titleEdit.text.toString()
            val desc = binding.descEdit.text.toString()

            if (task == null) {
                viewModel.addTask(Task(title = title, description = desc))
            } else {
                viewModel.updateTask(task!!.copy(title = title, description = desc))
            }
            finish()
        }
    }
}