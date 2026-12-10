package com.example.business_card_4.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.business_card_4.presentation.ui.screen.DetailScreen
import com.example.business_card_4.presentation.ui.screen.HomeScreen
import kotlinx.serialization.Serializable

@Serializable
object HomeRoute //список экранов, на которые будем переключаться

@Serializable
data class DetailRoute(val taskId: Int)

@Composable
fun AppNavigation() {
    val navController = rememberNavController() //переключает экраны

    NavHost( //показывает текущий экран
        navController = navController,
        startDestination = HomeRoute      // с какого экрана начинаем
    ) {
        composable<HomeRoute> {
            HomeScreen(
                onNextClick = { taskId ->
                    navController.navigate(DetailRoute(taskId = taskId))
                }
            )
        }
        composable<DetailRoute> { backStackEntry ->
            val route: DetailRoute = backStackEntry.toRoute()

            DetailScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}