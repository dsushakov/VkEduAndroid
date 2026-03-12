package com.example.vkeduandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.vkeduandroid.presentation.appdetails.AppDetailsScreen
import com.example.vkeduandroid.presentation.appscatalog.AppCatalogScreen
import com.example.vkeduandroid.presentation.theme.VkEducationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VkEducationTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = "catalog"
                ) {
                    composable ("catalog"){
                        AppCatalogScreen(navController)
                    }
                    composable ("details") {
                        AppDetailsScreen(
                            navController,
                            Modifier
                                .fillMaxSize()
                                .safeDrawingPadding()
                        )
                    }
                }

            }
        }
    }
}