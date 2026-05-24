package io.github.amandobriyal.wafflecamera.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import io.github.amandobriyal.wafflecamera.camera.Lens

private val rearLenses = listOf(Lens.Ultrawide, Lens.Wide, Lens.Telephoto)

@Composable
fun LensSwitcher(
    selected: Lens,
    onLensSelected: (Lens) -> Unit,
    modifier: Modifier = Modifier,
) {
    val visibleLenses = if (selected == Lens.Front) rearLenses else rearLenses
    Row(
        modifier = modifier
            .background(Color(0x66000000), RoundedCornerShape(28.dp))
            .padding(horizontal = 8.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        visibleLenses.forEach { lens ->
            val isActive = selected == lens
            Box(
                modifier = Modifier
                    .size(if (isActive) 44.dp else 36.dp)
                    .background(
                        color = if (isActive) Color(0x33FFFFFF) else Color.Transparent,
                        shape = CircleShape
                    )
                    .clickable { onLensSelected(lens) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = lens.label,
                    color = if (isActive) Color(0xFFFFD60A) else Color.White,
                    fontSize = if (isActive) 14.sp else 12.sp,
                    fontWeight = if (isActive) FontWeight.SemiBold else FontWeight.Medium
                )
            }
        }
    }
}
