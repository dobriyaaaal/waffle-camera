package io.github.amandobriyal.wafflecamera.ui.screens

import android.Manifest
import android.view.ViewGroup.LayoutParams.MATCH_PARENT
import android.widget.LinearLayout
import androidx.camera.view.PreviewView
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cameraswitch
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLifecycleOwner
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState
import io.github.amandobriyal.wafflecamera.camera.CameraController
import io.github.amandobriyal.wafflecamera.camera.CaptureMode
import io.github.amandobriyal.wafflecamera.camera.Lens
import io.github.amandobriyal.wafflecamera.ui.components.CaptureButton
import io.github.amandobriyal.wafflecamera.ui.components.LensSwitcher
import io.github.amandobriyal.wafflecamera.ui.components.ModeStrip
import kotlinx.coroutines.launch

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun CameraScreen() {
    val permissionState = rememberMultiplePermissionsState(
        permissions = listOf(Manifest.permission.CAMERA, Manifest.permission.RECORD_AUDIO)
    )

    if (!permissionState.allPermissionsGranted) {
        PermissionGate(onGrant = { permissionState.launchMultiplePermissionRequest() })
        return
    }
    CameraSurface()
}

@Composable
private fun PermissionGate(onGrant: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Text("Waffle Camera needs camera + mic access", color = Color.White)
            Button(onClick = onGrant) { Text("Grant") }
        }
    }
}

@Composable
private fun CameraSurface() {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val scope = rememberCoroutineScope()

    val controller = remember { CameraController(context, lifecycleOwner) }
    var lens by remember { mutableStateOf(Lens.Wide) }
    var mode by remember { mutableStateOf(CaptureMode.Photo) }
    var isCapturing by remember { mutableStateOf(false) }

    val previewView = remember {
        PreviewView(context).apply {
            layoutParams = LinearLayout.LayoutParams(MATCH_PARENT, MATCH_PARENT)
            scaleType = PreviewView.ScaleType.FILL_CENTER
            implementationMode = PreviewView.ImplementationMode.PERFORMANCE
        }
    }

    LaunchedEffect(lens) {
        runCatching { controller.bind(previewView, lens) }
    }

    DisposableEffect(Unit) {
        onDispose { controller.shutdown() }
    }

    Box(modifier = Modifier.fillMaxSize().background(Color.Black)) {
        AndroidView(
            factory = { previewView },
            modifier = Modifier.fillMaxSize()
        )

        // Top bar (placeholder for flash / hdr / settings in Phase 1)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0x66000000))
                .padding(top = 48.dp, bottom = 12.dp)
                .align(Alignment.TopCenter)
        )

        // Bottom controls stack
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter)
                .padding(bottom = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            LensSwitcher(
                selected = lens,
                onLensSelected = { lens = it }
            )
            ModeStrip(
                selected = mode,
                onModeSelected = { mode = it }
            )
            Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Box(modifier = Modifier.size(48.dp))
                CaptureButton(
                    isRecording = mode == CaptureMode.Video && isCapturing,
                    onClick = {
                        if (isCapturing) return@CaptureButton
                        isCapturing = true
                        scope.launch {
                            runCatching { controller.captureJpeg() }
                            isCapturing = false
                        }
                    }
                )
                IconButton(
                    onClick = {
                        lens = if (lens == Lens.Front) Lens.Wide else Lens.Front
                    },
                    modifier = Modifier
                        .size(48.dp)
                        .background(Color(0x66000000), CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.Default.Cameraswitch,
                        contentDescription = "Flip camera",
                        tint = Color.White
                    )
                }
            }
        }
    }
}

@Composable
private fun Row(
    modifier: Modifier = Modifier,
    horizontalArrangement: Arrangement.Horizontal = Arrangement.Start,
    verticalAlignment: Alignment.Vertical = Alignment.Top,
    content: @Composable () -> Unit
) {
    androidx.compose.foundation.layout.Row(
        modifier = modifier,
        horizontalArrangement = horizontalArrangement,
        verticalAlignment = verticalAlignment,
    ) { content() }
}
