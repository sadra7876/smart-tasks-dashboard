package com.example.smarttasksdashboard.database.db

import com.example.smarttasksdashboard.database.entity.Task
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map

object Tasks {
    private val _tasks = MutableStateFlow(
        listOf(
            Task(
                id = 0L,
                title = "Buy groceries",
                description = "Milk, Eggs, Bread",
                isCompleted = false,
                category = "Personal",
                imageUrl = null,
                createdAt = System.currentTimeMillis()
            ),
            Task(
                id = 1L,
                title = "Finish report",
                description = "Complete monthly sales report",
                isCompleted = true,
                category = "Work",
                imageUrl = null,
                createdAt = System.currentTimeMillis()
            ),
            Task(
                id = 2L,
                title = "Workout",
                description = "30 min cardio",
                isCompleted = false,
                category = "Health",
                imageUrl = null,
                createdAt = System.currentTimeMillis()
            ),
            Task(
                id = 3L,
                title = "Read book",
                description = "Read 20 pages",
                isCompleted = true,
                category = "Personal",
                imageUrl = null,
                createdAt = System.currentTimeMillis()
            ),
            Task(
                id = 4L,
                title = "Team meeting",
                description = "Discuss project updates",
                isCompleted = false,
                category = "Work",
                imageUrl = null,
                createdAt = System.currentTimeMillis()
            )
        )
    )

    val tasks: StateFlow<List<Task>> = _tasks.asStateFlow()

    fun addTask(task: Task) {
        val newTask = task.copy(id = _tasks.value.size.toLong())
        _tasks.value += newTask
    }

    fun findTask(taskId: Long): Flow<Task?> {
        return tasks.map { list ->
            list.find { it.id == taskId }
        }
    }
    fun deleteTask(taskId: Long) {
        _tasks.value = _tasks.value.filterNot { it.id == taskId }
    }

    fun updateTask(updated: Task) {
        _tasks.value = _tasks.value.map {
            if (it.id == updated.id) updated else it
        }
    }

    fun toggleComplete(taskId: Long) {
        _tasks.value = _tasks.value.map {
            if (it.id == taskId) it.copy(isCompleted = !it.isCompleted) else it
        }
    }
}