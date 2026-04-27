package com.example.smarttasksdashboard.navigation.graphs

import androidx.compose.animation.fadeIn
import androidx.compose.animation.scaleIn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavBackStackEntry
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.smarttasksdashboard.feature.addEdit.AddEditScreen
import com.example.smarttasksdashboard.feature.addEdit.AddEditViewModel
import com.example.smarttasksdashboard.feature.dashboard.DashboardScreen
import com.example.smarttasksdashboard.feature.detail.DetailScreen
import com.example.smarttasksdashboard.feature.detail.DetailViewModel
import com.example.smarttasksdashboard.navigation.Screen
import com.example.smarttasksdashboard.navigation.viewModelFactories.AddEditViewModelFactory
import com.example.smarttasksdashboard.navigation.viewModelFactories.DetailViewModelFactory


fun NavGraphBuilder.mainGraph(navController: NavController) {

    composable(Screen.Dashboard.route) { backStack ->

        DashboardScreen(
            viewModel = backStack.screenViewModel(navController),
            onTaskClick = { id ->
                navController.navigate(Screen.Detail.createRoute(id))
            },
            onAddClick = {
                navController.navigate(Screen.AddEdit.createRoute())
            },
            onEditClick = { id ->
                navController.navigate(Screen.AddEdit.createRoute(id))
            }
        )
    }

    composable(
        route = Screen.AddEdit.route,
        arguments = listOf(
            navArgument("taskId") {
                type = NavType.LongType
                defaultValue = -1L
            }
        )
    ) { backStack ->

        val taskId = backStack.arguments
            ?.getLong("taskId")
            ?.takeIf { it != -1L }

        val factory = remember {
            AddEditViewModelFactory(
                taskId
            )
        }

        val viewModel: AddEditViewModel = backStack.screenViewModel(navController, factory)

        AddEditScreen(
            viewModel = viewModel,
            onBackClick = { navController.popBackStack() },
            onSaved = {
                navController.popBackStack()
            }
        )
    }

    composable(
        route = Screen.Detail.route,
        arguments = listOf(navArgument("taskId") { type = NavType.LongType })
    ) { backStack ->

        val taskId = backStack.arguments?.getLong("taskId")?: 0L

        val factory = remember {
            DetailViewModelFactory(
                taskId
            )
        }

        val viewModel: DetailViewModel = backStack.screenViewModel(navController, factory)


        DetailScreen(
            viewModel = viewModel,
            onBackClick = { navController.popBackStack() },
            onEditClick = { id ->
                navController.navigate(Screen.AddEdit.createRoute(id))
            },
            onDeleted = {
                navController.popBackStack()
            }
        )
    }

}

@Composable
private inline fun <reified T : ViewModel> NavBackStackEntry.screenViewModel(
    navController: NavController,
    factory: ViewModelProvider.Factory? = null
):T {
    val navGraphRoute = destination.route ?: return viewModel<T>(factory = factory)
    val screenEntry = remember(this){
        navController.getBackStackEntry(navGraphRoute)
    }
    return viewModel<T>(screenEntry, factory = factory)
}

@Composable
private inline fun <reified T : ViewModel> NavBackStackEntry.graphViewModel(navController: NavController):T {
    val navGraphRoute = destination.parent?.route ?: return viewModel<T>()
    val graphEntry = remember(this) {
        navController.getBackStackEntry(navGraphRoute)
    }
    return viewModel<T>(graphEntry)
}