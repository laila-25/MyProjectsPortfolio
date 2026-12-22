package com.example.myprojectsportfolio.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myprojectsportfolio.ui.home.HomeScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = modifier
    ) {
        composable("home") {
            HomeScreen(
                onProjectClick = { project ->
                    navController.navigate(project.route)
                }
            )
        }
        composable("lemonade") {
            com.example.myprojectsportfolio.projects.lemonade.LemonadeScreen()
        }
        composable("diceroller") {
            com.example.myprojectsportfolio.projects.diceroller.DiceRollerScreen()
        }
        composable("taskmanager") {
            com.example.myprojectsportfolio.projects.taskmanager.TaskManagerScreen()
        }
        composable("quadrant") {
            com.example.myprojectsportfolio.projects.quadrant.ComposeQuadrantScreen()
        }
        composable("products") {
            com.example.myprojectsportfolio.projects.products.ProductsAppScreen()
        }
        composable("practicebasics") {
            PlaceholderScreen(title = "Practice Compose Basics")
        }
    }
}

@Composable
fun PlaceholderScreen(title: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "$title Screen (Coming Soon)")
    }
}
