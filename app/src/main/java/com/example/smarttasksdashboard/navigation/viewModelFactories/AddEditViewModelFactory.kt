package com.example.smarttasksdashboard.navigation.viewModelFactories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.smarttasksdashboard.feature.addEdit.AddEditViewModel

class AddEditViewModelFactory(
    private val taskId : Long?
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AddEditViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AddEditViewModel(taskId) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}