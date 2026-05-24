package io.github.amandobriyal.wafflecamera

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.core.view.WindowCompat
import io.github.amandobriyal.wafflecamera.ui.screens.CameraScreen
import io.github.amandobriyal.wafflecamera.ui.theme.WaffleCameraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent {
            WaffleCameraTheme {
                CameraScreen()
            }
        }
    }
}
