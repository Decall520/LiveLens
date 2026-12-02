package com.example.livelens.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val Scheme = lightColorScheme(
    primary = LensBlue, onPrimary = Color.White, primaryContainer = LensPale,
    onPrimaryContainer = LensDeep, secondary = Color(0xFF5374AA),
    background = LensBackground, onBackground = LensDeep,
    surface = Color.White, onSurface = LensDeep, onSurfaceVariant = LensMuted,
    outline = LensLine
)

@Composable
fun LiveLensTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = Scheme, typography = Typography,
        shapes = Shapes(small = RoundedCornerShape(12.dp), medium = RoundedCornerShape(18.dp), large = RoundedCornerShape(24.dp)),
        content = content
    )
}
