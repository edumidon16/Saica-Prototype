package com.example.saicaprototype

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
import com.example.saicaprototype.presentation.navigation.NavigationWrapper
import com.example.saicaprototype.ui.theme.SaicaPrototypeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SaicaPrototypeTheme {
                NavigationWrapper()
                /*Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    com.example.saicaprototype.presentation.screens.agenda.AgendaScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }*/
            }
        }
    }
}

