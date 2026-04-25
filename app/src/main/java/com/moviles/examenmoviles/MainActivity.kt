package com.moviles.examenmoviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.moviles.examenmoviles.screens.SpaceListScreen
import com.moviles.examenmoviles.ui.theme.CoworkSpaceTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoworkSpaceTheme {
                SpaceListScreen(
                    onSpaceClick = { spaceId ->
                        // Navigation logic will go here
                    }
                )
            }
        }
    }
}
