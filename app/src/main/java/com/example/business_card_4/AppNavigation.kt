package com.example.business_card_4

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

enum class Screen { Home, Profile } //список экранов, на которые будем переключаться

@Composable
fun AppNavigation() {
    val navController = rememberNavController() //переключает экраны

    NavHost( //показывает текущий экран
        navController = navController,
        startDestination = Screen.Profile.name      // с какого экрана начинаем
    ) {
        composable(Screen.Profile.name) { //route адрес маршрута к экрану
            ProfileScreen(
                onNextClick = { navController.navigate(Screen.Profile.name) }
            )
        }
        composable(Screen.Home.name) {
            HomeScreen(
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}