package com.raptorid.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.raptorid.app.navigation.RaptorApp
import com.raptorid.app.ui.theme.RaptorIdTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RaptorIdTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    RaptorApp()
                }
            }
        }
    }
}
