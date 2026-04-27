package com.example.smarttasksdashboard.navigation.navHost

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.navigation
import com.example.smarttasksdashboard.navigation.Screen
import com.example.smarttasksdashboard.navigation.graphs.mainGraph

@Composable
fun NavHostContent(
    modifier: Modifier = Modifier,
    initialRoute: String = "MainScreens",
    startDestination: String = Screen.Dashboard.route,
    navController: NavHostController
) {
    NavHost(
        modifier = modifier,
        navController = navController,
        startDestination = initialRoute,
        enterTransition = {
            slideInHorizontally { it } + fadeIn()
        },
        exitTransition = {
            slideOutHorizontally { -it } + fadeOut()
        },
        popEnterTransition = {
            slideInHorizontally { -it } + fadeIn()
        },
        popExitTransition = {
            slideOutHorizontally { it } + fadeOut()
        }
    ) {
        navigation(route = "MainScreens", startDestination = startDestination,) {
            mainGraph(navController)
        }
    }
}
