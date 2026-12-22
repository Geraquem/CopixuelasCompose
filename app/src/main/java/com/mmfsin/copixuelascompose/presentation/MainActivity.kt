package com.mmfsin.copixuelascompose.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.mmfsin.copixuelascompose.presentation.core.navigation.NavigationMain
import com.mmfsin.copixuelascompose.presentation.core.theme.CopixuelasComposeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CopixuelasComposeTheme { NavigationMain() }
        }
    }
}