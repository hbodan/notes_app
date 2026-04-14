package com.example.practica3.ui.data

enum class TaskStatus { EN_ESPERA, EN_PROCESO, FINALIZADO }

data class Task(
    val id: Int,
    val title: String,
    val description: String,
    val status: TaskStatus
)