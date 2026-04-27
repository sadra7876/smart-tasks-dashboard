package com.example.smarttasksdashboard.feature.dashboard

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarttasksdashboard.database.db.Tasks
import com.example.smarttasksdashboard.database.entity.Task
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class DashboardViewModel : ViewModel() {

    private val tasksFlow = Tasks.tasks

    var searchQuery by mutableStateOf("")
        private set

    var selectedCategory by mutableStateOf<String?>(null)
        private set

    val categories: StateFlow<List<String>> =
        tasksFlow.map { list ->
            list.map { it.category }.distinct()
        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    val tasks: StateFlow<List<Task>> =
        combine(tasksFlow, snapshotFlow { searchQuery }, snapshotFlow { selectedCategory }) { tasks, query, category ->
            tasks.filter {
                val matchesQuery = it.title.contains(query, true)
                val matchesCategory = category == null || it.category == category
                matchesQuery && matchesCategory
            }
        }.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    val completedCount: StateFlow<Int> =
        tasksFlow.map { list -> list.count { it.isCompleted } }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    fun onSearchChange(value: String) {
        searchQuery = value
    }

    fun onCategorySelected(category: String?) {
        selectedCategory = if (selectedCategory == category) null else category
    }

    fun toggleTask(task: Task) {
        Tasks.toggleComplete(task.id)
    }

    fun deleteTask(task: Task) {
        Tasks.deleteTask(task.id)
    }
}