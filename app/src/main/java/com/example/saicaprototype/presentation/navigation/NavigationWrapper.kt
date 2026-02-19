package com.example.saicaprototype.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import androidx.navigation.compose.composable
import com.example.saicaprototype.presentation.screens.agenda.AgendaScreen
import com.example.saicaprototype.presentation.screens.login.LoginScreen
import com.example.saicaprototype.presentation.screens.weather.WeatherScreen


@Composable
fun NavigationWrapper(){
    val navController: NavHostController = rememberNavController()
    NavHost(navController = navController, startDestination = LoginRoute){
        composable<LoginRoute>{
            LoginScreen(navigateToDetail = {navController.navigate(AgendaRoute)})
        }
        composable<AgendaRoute> {
            AgendaScreen()
        }
        composable<WeatherRoute> {
            WeatherScreen()
        }

    }

}