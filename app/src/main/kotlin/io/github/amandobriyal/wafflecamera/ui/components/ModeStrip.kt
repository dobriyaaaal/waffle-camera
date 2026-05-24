package io.github.amandobriyal.wafflecamera.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.amandobriyal.wafflecamera.camera.CaptureMode

@Composable
fun ModeStrip(
    selected: CaptureMode,
    onModeSelected: (CaptureMode) -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .background(Color.Transparent, RoundedCornerShape(24.dp))
            .padding(horizontal = 12.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        CaptureMode.entries.forEach { mode ->
            val isActive = selected == mode
            Text(
                text = mode.name.uppercase(),
                color = if (isActive) Color(0xFFFFD60A) else Color.White.copy(alpha = 0.7f),
                fontSize = 12.sp,
                fontWeight = if (isActive) FontWeight.SemiBold else FontWeight.Medium,
                modifier = Modifier
                    .clickable { onModeSelected(mode) }
                    .padding(vertical = 4.dp, horizontal = 6.dp)
            )
        }
    }
}
