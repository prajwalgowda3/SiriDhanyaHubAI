package com.prajwal.siridhanyahub.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val AppColors = lightColorScheme(

    primary = MilletGreen,
    secondary = EarthBrown,

    background = CreamBackground,
    surface = CardBackground,

    onPrimary = CardBackground,
    onBackground = PrimaryText,
    onSurface = PrimaryText
)

@Composable
fun SiriDhanyaHubTheme(
    content: @Composable () -> Unit
) {

    MaterialTheme(
        colorScheme = AppColors,
        typography = Typography,
        content = content
    )
}