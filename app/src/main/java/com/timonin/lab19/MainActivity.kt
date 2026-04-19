package com.timonin.lab19

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.timonin.lab19.navigation.Screen
import com.timonin.lab19.ui.theme.Lab19Theme
import com.timonin.lab19.ui.theme.screens.BookDetailScreen
import com.timonin.lab19.ui.theme.screens.BookListScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Lab19Theme{
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = Screen.BookList.route
                ) {
                    composable(Screen.BookList.route) {
                        BookListScreen(navController)
                    }
                    composable(
                        route = Screen.BookDetail.route,
                        arguments = listOf(navArgument("bookId") { type = NavType.IntType })
                    ) { backStackEntry ->
                        val bookId = backStackEntry.arguments?.getInt("bookId") ?: 1
                        BookDetailScreen(bookId = bookId, navController = navController)
                    }
                }
            }
        }
    }
}