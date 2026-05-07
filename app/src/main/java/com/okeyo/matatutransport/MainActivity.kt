package com.okeyo.matatutransport

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.okeyo.matatutransport.navigation.AppNavigation
import com.okeyo.matatutransport.ui.theme.MatatutransportTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MatatutransportTheme {
                val navController = rememberNavController()
                AppNavigation(navController)
            }
        }
    }
}
