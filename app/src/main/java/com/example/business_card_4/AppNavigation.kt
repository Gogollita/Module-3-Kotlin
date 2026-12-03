package com.example.business_card_4

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import kotlinx.serialization.Serializable

@Serializable
object ProfileRoute

@Serializable
object HomeRoute //список экранов, на которые будем переключаться

@Composable
fun AppNavigation() {
    val navController = rememberNavController() //переключает экраны

    NavHost( //показывает текущий экран
        navController = navController,
        startDestination = ProfileRoute      // с какого экрана начинаем
    ) {
        composable<ProfileRoute> { //route адрес маршрута к экрану
            ProfileScreen(
                onNextClick = { navController.navigate(HomeRoute) }
            )
        }
        composable<HomeRoute> {
            HomeScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}