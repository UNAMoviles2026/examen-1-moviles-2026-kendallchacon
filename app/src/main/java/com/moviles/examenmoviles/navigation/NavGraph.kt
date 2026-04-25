package com.moviles.examenmoviles.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.moviles.examenmoviles.screens.SpaceDetailScreen
import com.moviles.examenmoviles.screens.SpaceListScreen

sealed class Screen(val route: String) {
    object SpaceList : Screen("spaces")
    object SpaceDetail : Screen("space_detail/{id}") {
        fun createRoute(id: String) = "space_detail/$id"
    }
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.SpaceList.route
    ) {
        composable(route = Screen.SpaceList.route) {
            SpaceListScreen(
                onSpaceClick = { spaceId ->
                    navController.navigate(Screen.SpaceDetail.createRoute(spaceId))
                }
            )
        }
        composable(
            route = Screen.SpaceDetail.route,
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStackEntry ->
            val spaceId = backStackEntry.arguments?.getString("id") ?: ""
            SpaceDetailScreen(
                spaceId = spaceId,
                onBackClick = {
                    navController.popBackStack()
                },
                onReserveClick = {
                }
            )
        }
    }
}
