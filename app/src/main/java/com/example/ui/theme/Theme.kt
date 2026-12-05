package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val DarkColorScheme = darkColorScheme(
    primary = BrightGold,
    onPrimary = ObsidianBlack,
    primaryContainer = GoldTintDark,
    onPrimaryContainer = BrightGold,
    secondary = PureWhite,
    onSecondary = ObsidianBlack,
    secondaryContainer = CharcoalElevated,
    onSecondaryContainer = PureWhite,
    tertiary = ChampagneGold,
    onTertiary = ObsidianBlack,
    background = ObsidianBlack,
    onBackground = PureWhite,
    surface = OnyxSurface,
    onSurface = PureWhite,
    surfaceVariant = CharcoalElevated,
    onSurfaceVariant = LightMuted,
    outline = GraphiteOutline,
    outlineVariant = CharcoalElevated,
    error = CrimsonError,
    onError = PureWhite
)

private val LightColorScheme = lightColorScheme(
    primary = ObsidianBlack,
    onPrimary = PureWhite,
    primaryContainer = GoldTintLight,
    onPrimaryContainer = DeepBronzeGold,
    secondary = DeepBronzeGold,
    onSecondary = PureWhite,
    secondaryContainer = PearlSurface,
    onSecondaryContainer = JetInk,
    tertiary = ChampagneGold,
    onTertiary = ObsidianBlack,
    background = IvoryPaper,
    onBackground = JetInk,
    surface = PureWhite,
    onSurface = JetInk,
    surfaceVariant = PearlSurface,
    onSurfaceVariant = SlateGray,
    outline = SoftDividerLight,
    outlineVariant = PearlSurface,
    error = CrimsonError,
    onError = PureWhite
)

val AppShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(14.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun PandeyPrintingTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}
