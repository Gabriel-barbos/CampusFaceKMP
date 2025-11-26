package org.example.project

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import ui.navigation.Navigator
import ui.navigation.Screen
import ui.screens.LoginScreen      // ← MUDOU AQUI
import ui.screens.RegisterScreen   // ← MUDOU AQUI


@Composable
fun App() {
    val navigator = remember { Navigator() }

    MaterialTheme {
        when (navigator.currentScreen) {
            Screen.Login -> LoginScreen(navigator)
            Screen.Register -> RegisterScreen(navigator)
            Screen.Home -> HomeScreen(navigator)
        }
    }
}

@Composable
fun HomeScreen(navigator: Navigator) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.fillMaxSize()
    ) {
        Text("Home - Usuário: ${navigator.currentUser?.name}")
    }
}