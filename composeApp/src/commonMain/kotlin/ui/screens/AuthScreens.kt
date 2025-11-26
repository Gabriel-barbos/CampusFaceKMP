package ui.screens

import androidx.compose.runtime.Composable
import ui.navigation.Navigator
import ui.screens.auth.LoginScreenDesktop
import ui.screens.auth.LoginScreenMobile
import ui.screens.auth.RegisterScreenDesktop
import ui.screens.auth.RegisterScreenMobile
import ui.utils.DeviceType
import ui.utils.currentDevice

@Composable
fun LoginScreen(navigator: Navigator) {
    when (currentDevice()) {
        DeviceType.MOBILE -> LoginScreenMobile(navigator)
        DeviceType.DESKTOP -> LoginScreenDesktop(navigator)
    }
}

@Composable
fun RegisterScreen(navigator: Navigator) {
    when (currentDevice()) {
        DeviceType.MOBILE -> RegisterScreenMobile(navigator)
        DeviceType.DESKTOP -> RegisterScreenDesktop(navigator)
    }
}