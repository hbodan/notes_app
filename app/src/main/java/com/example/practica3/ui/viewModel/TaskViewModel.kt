package com.example.practica3.ui.viewModel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.practica3.ui.data.Task
import com.example.practica3.ui.data.TaskStatus

class TaskViewModel : ViewModel() {
    private val _tasks = mutableStateListOf<Task>()
    val tasks: List<Task> get() = _tasks

    fun addTask(title: String, description: String) {
        val newTask = Task(_tasks.size, title, description, TaskStatus.EN_ESPERA)
        _tasks.add(newTask)
    }

    fun updateStatus(taskId: Int, newStatus: TaskStatus) {
        val index = _tasks.indexOfFirst { it.id == taskId }
        if (index != -1) {
            _tasks[index] = _tasks[index].copy(status = newStatus)
        }
    }
}