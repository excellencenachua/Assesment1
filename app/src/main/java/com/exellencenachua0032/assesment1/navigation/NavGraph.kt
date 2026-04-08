package com.exellencenachua0032.assesment1.navigation
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.exellencenachua0032.assesment1.ui.screen.DetailScreen
import com.exellencenachua0032.assesment1.ui.screen.HomeScreen

@Composable
fun NavGraph() {

    val navController = rememberNavController()

    NavHost(navController, startDestination = "home") {

        composable("home") {
            HomeScreen(navController)
        }

        composable("detail/{nama}") { backStackEntry ->

            val nama =
                backStackEntry.arguments?.getString("nama") ?: ""

            DetailScreen(navController, nama)
        }
    }
}
