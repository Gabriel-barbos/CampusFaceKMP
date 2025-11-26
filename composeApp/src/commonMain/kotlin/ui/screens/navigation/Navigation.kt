package ui.navigation

import androidx.compose.runtime.*
import data.model.User

sealed class Screen {
    object Login : Screen()
    object Register : Screen()
    object Home : Screen()
}

class Navigator {
    var currentScreen by mutableStateOf<Screen>(Screen.Login)
    var currentUser by mutableStateOf<User?>(null)

    fun navigateTo(screen: Screen) {
        currentScreen = screen
    }

    fun setUser(user: User) {
        currentUser = user
        navigateTo(Screen.Home)
    }

    fun logout() {
        currentUser = null
        navigateTo(Screen.Login)
    }
}