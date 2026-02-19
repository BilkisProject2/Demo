package com.example.demo.Activitys

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.demo.Adapter.TaskAdapter
import com.example.demo.ViewModel.TaskViewModel
import com.example.demo.databinding.ActivityMainBinding
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: TaskViewModel by viewModels()
    private lateinit var adapter: TaskAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = TaskAdapter(
            onCheck = { viewModel.updateTask(it) },
            onClick = {

                startActivity(
                    Intent(this, TaskDetailActivity::class.java).putExtra("task", it)
                )
            }
        )

        binding.recyclerView.adapter = adapter
        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        viewModel.tasks.observe(this) {
            adapter.submitList(it)
        }

        binding.fab.setOnClickListener {
            startActivity(Intent(this, TaskDetailActivity::class.java))
        }
    }
}