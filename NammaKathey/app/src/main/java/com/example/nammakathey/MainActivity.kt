package com.example.nammakathey

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.nammakathey.ui.theme.NammaKatheyTheme
import com.example.nammakathey.ui.screens.HomeScreen
import com.example.nammakathey.ui.screens.StoriesScreen
import com.example.nammakathey.ui.screens.QuizScreen
import com.example.nammakathey.ui.screens.BadgesScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NammaKatheyTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    
                    NavHost(navController = navController, startDestination = "home") {
                        composable("home") { HomeScreen(navController) }
                        composable("stories") { StoriesScreen(navController) }
                        composable("quiz") { QuizScreen(navController) }
                        composable("badges") { BadgesScreen(navController) }
                    }
                }
            }
        }
    }
}
