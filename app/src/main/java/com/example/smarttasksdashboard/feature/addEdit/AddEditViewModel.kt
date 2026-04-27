package com.example.smarttasksdashboard.feature.addEdit

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.smarttasksdashboard.database.db.Tasks
import com.example.smarttasksdashboard.database.entity.Task

class AddEditViewModel(
    private val taskId: Long? = null
) : ViewModel() {

    var title by mutableStateOf("")
        private set

    var description by mutableStateOf("")
        private set

    var category by mutableStateOf("Personal")
        private set

    val isEdit = taskId != null

    init {
        if (isEdit) {
            val task = Tasks.tasks.value.find { it.id == taskId }
            task?.let {
                title = it.title
                description = it.description
                category = it.category
            }
        }
    }

    fun onTitleChange(value: String) {
        title = value
    }

    fun onDescriptionChange(value: String) {
        description = value
    }

    fun onCategoryChange(value: String) {
        category = value
    }

    fun save(onDone: () -> Unit) {
        if (title.isBlank()) return

        if (isEdit) {
            val updated = Task(
                id = taskId!!,
                title = title,
                description = description,
                isCompleted = false,
                category = category,
                imageUrl = null,
                createdAt = System.currentTimeMillis()
            )
            Tasks.updateTask(updated)
        } else {
            val newTask = Task(
                id = 0L,
                title = title,
                description = description,
                isCompleted = false,
                category = category,
                imageUrl = null,
                createdAt = System.currentTimeMillis()
            )
            Tasks.addTask(newTask)
        }

        onDone()
    }
}