package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val LightColors = lightColorScheme(
    primary = MedPrimaryBlue,
    onPrimary = Color.White,
    primaryContainer = MedSkyTint,
    onPrimaryContainer = MedNavy,
    secondary = MedEmeraldDark,
    onSecondary = Color.White,
    secondaryContainer = MedEmeraldSoft,
    onSecondaryContainer = Color(0xFF064E3B),
    tertiary = MedAzure,
    onTertiary = Color.White,
    tertiaryContainer = Color(0xFFCFFAFE),
    onTertiaryContainer = Color(0xFF164E63),
    background = MedIceBg,
    onBackground = MedSlate900,
    surface = Color.White,
    onSurface = MedSlate900,
    surfaceVariant = MedSlate100,
    onSurfaceVariant = MedSlate500,
    outline = Color(0xFFCBD5E1),
    outlineVariant = Color(0xFFE2E8F0),
    error = MedCrimson,
    onError = Color.White,
    errorContainer = MedCrimsonSoft,
    onErrorContainer = Color(0xFF7F1D1D)
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFF38BDF8),
    onPrimary = Color(0xFF042636),
    primaryContainer = Color(0xFF0C3B54),
    onPrimaryContainer = Color(0xFFE0F2FE),
    secondary = MedEmerald,
    onSecondary = Color(0xFF022C22),
    secondaryContainer = Color(0xFF064E3B),
    onSecondaryContainer = Color(0xFFD1FAE5),
    tertiary = Color(0xFF22D3EE),
    onTertiary = Color(0xFF083344),
    tertiaryContainer = Color(0xFF164E63),
    onTertiaryContainer = Color(0xFFCFFAFE),
    background = MedSlate900,
    onBackground = Color(0xFFF1F5F9),
    surface = MedSlate800,
    onSurface = Color(0xFFF1F5F9),
    surfaceVariant = MedSlate700,
    onSurfaceVariant = MedSlate300,
    outline = Color(0xFF334E63),
    outlineVariant = Color(0xFF1F3647),
    error = Color(0xFFF87171),
    onError = Color(0xFF450A0A),
    errorContainer = Color(0xFF7F1D1D),
    onErrorContainer = Color(0xFFFEE2E2)
)

val AcademyShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun DawoodzaiTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    isPashto: Boolean = false,
    content: @Composable () -> Unit
) {
    val layoutDirection = if (isPashto) LayoutDirection.Rtl else LayoutDirection.Ltr
    CompositionLocalProvider(LocalLayoutDirection provides layoutDirection) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkColors else LightColors,
            typography = buildAcademyTypography(isPashto),
            shapes = AcademyShapes,
            content = content
        )
    }
}
