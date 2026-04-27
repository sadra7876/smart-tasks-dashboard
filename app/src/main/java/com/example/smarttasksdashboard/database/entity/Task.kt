package com.example.smarttasksdashboard.database.entity

data class Task(
    val id: Long,
    val title: String,
    val description: String,
    val isCompleted: Boolean,
    val category: String,
    val imageUrl: String?,
    val createdAt: Long
)