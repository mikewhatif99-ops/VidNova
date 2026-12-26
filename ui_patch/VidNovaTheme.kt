package com.vidnova.app.ui.theme

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

val NovaBg = Color(0xFF090B14)
val NovaSurface = Color(0xFF121626)
val NovaSurfaceHigh = Color(0xFF1A2036)
val NovaPink = Color(0xFFFF2AD4)
val NovaPurple = Color(0xFF6A3BFF)
val NovaCyan = Color(0xFF00E5FF)
val NovaText = Color(0xFFF5F7FF)
val NovaMuted = Color(0xFF9AA3C7)

val NovaGradient = Brush.horizontalGradient(
    colors = listOf(NovaPink, NovaPurple, NovaCyan)
)

private val VidNovaDarkScheme = darkColorScheme(
    primary = NovaCyan,
    secondary = NovaPink,
    tertiary = NovaPurple,
    background = NovaBg,
    surface = NovaSurface,
    surfaceVariant = NovaSurfaceHigh,
    onPrimary = NovaBg,
    onBackground = NovaText,
    onSurface = NovaText,
    onSurfaceVariant = NovaMuted
)

@Composable
fun VidNovaTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = VidNovaDarkScheme,
        content = content
    )
}

@Composable
fun NovaGlassCard(
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = NovaSurface.copy(alpha = 0.92f),
        border = BorderStroke(1.dp, NovaCyan.copy(alpha = 0.22f))
    ) {
        Box(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        listOf(NovaSurfaceHigh.copy(alpha = 0.55f), NovaBg.copy(alpha = 0.85f))
                    )
                ),
            content = content
        )
    }
}
