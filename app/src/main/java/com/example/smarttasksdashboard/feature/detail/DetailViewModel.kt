package com.example.smarttasksdashboard.feature.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.smarttasksdashboard.database.db.Tasks
import com.example.smarttasksdashboard.database.entity.Task
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class DetailViewModel(
    private val taskId: Long
) : ViewModel() {

    val task: StateFlow<Task?> =
        Tasks.findTask(taskId)
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5000),
                null
            )

    fun toggleComplete() {
        Tasks.toggleComplete(taskId)
    }

    fun delete(onDeleted: () -> Unit) {
        Tasks.deleteTask(taskId)
        onDeleted()
    }
}