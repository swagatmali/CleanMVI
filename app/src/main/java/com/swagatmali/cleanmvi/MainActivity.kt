package com.swagatmali.cleanmvi

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.swagatmali.cleanmvi.presentation.StudentScreen
import com.swagatmali.cleanmvi.ui.theme.CleanMVITheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CleanMVITheme {
                StudentScreen()
            }
        }
    }
}
