package com.example.smarttasksdashboard.navigation

sealed class Screen(val route: String) {

    data object Dashboard : Screen("dashboard")

    data object Detail : Screen("detail/{taskId}") {
        fun createRoute(taskId: Long) = "detail/$taskId"
    }

    data object AddEdit : Screen("add_edit?taskId={taskId}") {
        fun createRoute(taskId: Long? = null): String {
            return if (taskId != null) {
                "add_edit?taskId=$taskId"
            } else {
                "add_edit"
            }
        }
    }
}