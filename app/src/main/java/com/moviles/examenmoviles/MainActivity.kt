package com.moviles.examenmoviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.moviles.examenmoviles.navigation.AppNavigation
import com.moviles.examenmoviles.ui.theme.CoworkSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CoworkSpaceTheme {
                AppNavigation()
            }
        }
    }
}
