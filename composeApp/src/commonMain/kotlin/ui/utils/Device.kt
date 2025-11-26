package ui.utils

import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalWindowInfo

enum class DeviceType {
    MOBILE, DESKTOP
}

@Composable
fun currentDevice(): DeviceType {
    val window = LocalWindowInfo.current

    return if (window.containerSize.width < 700) {
        DeviceType.MOBILE
    } else {
        DeviceType.DESKTOP
    }
}
