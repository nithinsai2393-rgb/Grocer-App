package com.example.grocer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.grocer.ui.category.CategoryScreen
import com.example.grocer.ui.item.ItemScreen
import com.example.grocer.ui.theme.GrocerTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GrocerTheme {
                GrocerAppNavHost()
            }
        }
    }
}

@Composable
fun GrocerAppNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = "categories") {
        composable("categories") {
            CategoryScreen(
                onCategoryClick = { categoryId ->
                    navController.navigate("items/$categoryId")
                }
            )
        }
        composable(
            "items/{categoryId}",
            arguments = listOf(navArgument("categoryId") { type = NavType.IntType })
        ) { backStackEntry ->
            ItemScreen(
                onNavigateUp = { navController.navigateUp() },
                backStackEntry = backStackEntry
            )
        }
    }
}
