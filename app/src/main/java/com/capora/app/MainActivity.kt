package com.capora.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.capora.app.ui.navigation.CaporaNavGraph
import com.capora.app.ui.theme.CaporaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CaporaTheme {
                CaporaNavGraph()
            }
        }
    }
}
