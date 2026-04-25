package com.moviles.examenmoviles.navigation

import androidx.compose.runtime.Composable

sealed class Screen(val route: String) {
    object SpaceList : Screen("space_list")
    object SpaceDetail : Screen("space_detail/{spaceId}") {
        fun createRoute(spaceId: String) = "space_detail/$spaceId"
    }
}

@Composable
fun AppNavigation() {
    // Placeholder for NavHost
}
