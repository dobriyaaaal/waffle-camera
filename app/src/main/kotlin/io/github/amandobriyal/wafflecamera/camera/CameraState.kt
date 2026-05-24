package io.github.amandobriyal.wafflecamera.camera

import androidx.camera.core.CameraSelector

/**
 * Lens identity exposed in the UI. Phase 0 maps Wide / Front directly to
 * CameraSelector defaults; Ultrawide and Telephoto will be resolved via
 * physical camera IDs in Phase 1.
 */
enum class Lens(val label: String) {
    Ultrawide("0.6x"),
    Wide("1x"),
    Telephoto("3x"),
    Front("Front");

    fun toSelector(): CameraSelector = when (this) {
        Front -> CameraSelector.DEFAULT_FRONT_CAMERA
        else -> CameraSelector.DEFAULT_BACK_CAMERA
    }
}

enum class CaptureMode { Photo, Video }

data class CameraUiState(
    val lens: Lens = Lens.Wide,
    val mode: CaptureMode = CaptureMode.Photo,
    val isCapturing: Boolean = false,
    val isRecording: Boolean = false,
    val lastImageThumbnail: String? = null,
    val errorMessage: String? = null,
)
