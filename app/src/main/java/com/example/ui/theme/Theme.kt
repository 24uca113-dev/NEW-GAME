package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val FreeFireSkDarkColorScheme = darkColorScheme(
    primary = NeonCrimson,
    onPrimary = TextPrimary,
    primaryContainer = DeepCrimson,
    onPrimaryContainer = TextPrimary,
    secondary = BlazeOrange,
    onSecondary = ObsidianBlack,
    secondaryContainer = ElevatedPanel,
    onSecondaryContainer = AmberFire,
    tertiary = ElectricYellow,
    onTertiary = ObsidianBlack,
    tertiaryContainer = TacticalCard,
    onTertiaryContainer = ElectricYellow,
    background = ObsidianBlack,
    onBackground = TextPrimary,
    surface = CarbonSurface,
    onSurface = TextPrimary,
    surfaceVariant = TacticalCard,
    onSurfaceVariant = TextSecondary,
    outline = TacticalBorder,
    outlineVariant = ElevatedPanel,
    error = NeonCrimson,
    onError = TextPrimary
)

val FreeFireSkShapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun FreeFireSkTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = FreeFireSkDarkColorScheme,
        typography = FreeFireSkTypography,
        shapes = FreeFireSkShapes,
        content = content
    )
}
