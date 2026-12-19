package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.data.model.AppThemePalette

data class ThemePaletteSwatch(
    val palette: AppThemePalette,
    val lightPrimary: Color,
    val lightSecondary: Color,
    val lightBackground: Color,
    val darkPrimary: Color,
    val darkSecondary: Color,
    val darkBackground: Color
)

val ThemePaletteSwatches: List<ThemePaletteSwatch> = listOf(
    ThemePaletteSwatch(
        palette = AppThemePalette.EMERALD_GOLD,
        lightPrimary = EmeraldPrimary,
        lightSecondary = GoldSecondary,
        lightBackground = IvoryBackground,
        darkPrimary = NightEmeraldPrimary,
        darkSecondary = NightGoldSecondary,
        darkBackground = NightBackground
    ),
    ThemePaletteSwatch(
        palette = AppThemePalette.MAKKAH_NIGHT,
        lightPrimary = MakkahLightPrimary,
        lightSecondary = MakkahLightSecondary,
        lightBackground = MakkahLightBg,
        darkPrimary = MakkahDarkPrimary,
        darkSecondary = MakkahDarkSecondary,
        darkBackground = MakkahDarkBg
    ),
    ThemePaletteSwatch(
        palette = AppThemePalette.ANDALUSIAN_SAPPHIRE,
        lightPrimary = AndalusLightPrimary,
        lightSecondary = AndalusLightSecondary,
        lightBackground = AndalusLightBg,
        darkPrimary = AndalusDarkPrimary,
        darkSecondary = AndalusDarkSecondary,
        darkBackground = AndalusDarkBg
    ),
    ThemePaletteSwatch(
        palette = AppThemePalette.MADINAH_OLIVE,
        lightPrimary = MadinahLightPrimary,
        lightSecondary = MadinahLightSecondary,
        lightBackground = MadinahLightBg,
        darkPrimary = MadinahDarkPrimary,
        darkSecondary = MadinahDarkSecondary,
        darkBackground = MadinahDarkBg
    ),
    ThemePaletteSwatch(
        palette = AppThemePalette.DAMASCUS_ROSE,
        lightPrimary = RoseLightPrimary,
        lightSecondary = RoseLightSecondary,
        lightBackground = RoseLightBg,
        darkPrimary = RoseDarkPrimary,
        darkSecondary = RoseDarkSecondary,
        darkBackground = RoseDarkBg
    ),
    ThemePaletteSwatch(
        palette = AppThemePalette.DESERT_SAND,
        lightPrimary = OudLightPrimary,
        lightSecondary = OudLightSecondary,
        lightBackground = OudLightBg,
        darkPrimary = OudDarkPrimary,
        darkSecondary = OudDarkSecondary,
        darkBackground = OudDarkBg
    )
)

private val EmeraldLightColorScheme = lightColorScheme(
    primary = EmeraldPrimary,
    onPrimary = EmeraldOnPrimary,
    primaryContainer = EmeraldPrimaryContainer,
    onPrimaryContainer = EmeraldOnPrimaryContainer,
    secondary = GoldSecondary,
    onSecondary = GoldOnSecondary,
    secondaryContainer = GoldSecondaryContainer,
    onSecondaryContainer = GoldOnSecondaryContainer,
    tertiary = SageTertiary,
    onTertiary = SageOnTertiary,
    tertiaryContainer = SageTertiaryContainer,
    onTertiaryContainer = SageOnTertiaryContainer,
    background = IvoryBackground,
    onBackground = IvoryOnBackground,
    surface = WarmSurface,
    onSurface = WarmOnSurface,
    surfaceVariant = WarmSurfaceVariant,
    onSurfaceVariant = WarmOnSurfaceVariant,
    outline = SoftOutline,
    error = ErrorCrimson
)

private val EmeraldDarkColorScheme = darkColorScheme(
    primary = NightEmeraldPrimary,
    onPrimary = NightEmeraldOnPrimary,
    primaryContainer = NightEmeraldPrimaryContainer,
    onPrimaryContainer = NightEmeraldOnPrimaryContainer,
    secondary = NightGoldSecondary,
    onSecondary = NightGoldOnSecondary,
    secondaryContainer = NightGoldSecondaryContainer,
    onSecondaryContainer = NightGoldOnSecondaryContainer,
    tertiary = NightSageTertiary,
    onTertiary = NightSageOnTertiary,
    tertiaryContainer = NightSageTertiaryContainer,
    onTertiaryContainer = NightSageOnTertiaryContainer,
    background = NightBackground,
    onBackground = NightOnBackground,
    surface = NightSurface,
    onSurface = NightOnSurface,
    surfaceVariant = NightSurfaceVariant,
    onSurfaceVariant = NightOnSurfaceVariant,
    outline = NightOutline,
    error = NightErrorCrimson
)

private val MakkahLightColorScheme = lightColorScheme(
    primary = MakkahLightPrimary,
    onPrimary = MakkahLightOnPrimary,
    primaryContainer = MakkahLightPrimaryContainer,
    onPrimaryContainer = MakkahLightOnPrimaryContainer,
    secondary = MakkahLightSecondary,
    onSecondary = MakkahLightOnSecondary,
    secondaryContainer = MakkahLightSecondaryContainer,
    onSecondaryContainer = MakkahLightOnSecondaryContainer,
    tertiary = MakkahLightPrimary,
    onTertiary = MakkahLightOnPrimary,
    tertiaryContainer = MakkahLightPrimaryContainer,
    onTertiaryContainer = MakkahLightOnPrimaryContainer,
    background = MakkahLightBg,
    onBackground = MakkahLightOnBg,
    surface = MakkahLightSurface,
    onSurface = MakkahLightOnBg,
    surfaceVariant = MakkahLightSurfaceVariant,
    onSurfaceVariant = MakkahLightOnSurfaceVar,
    outline = MakkahLightOutline,
    error = ErrorCrimson
)

private val MakkahDarkColorScheme = darkColorScheme(
    primary = MakkahDarkPrimary,
    onPrimary = MakkahDarkOnPrimary,
    primaryContainer = MakkahDarkPrimaryContainer,
    onPrimaryContainer = MakkahDarkOnPrimaryContainer,
    secondary = MakkahDarkSecondary,
    onSecondary = MakkahDarkOnSecondary,
    secondaryContainer = MakkahDarkSecondaryContainer,
    onSecondaryContainer = MakkahDarkOnSecondaryContainer,
    tertiary = MakkahDarkPrimary,
    onTertiary = MakkahDarkOnPrimary,
    tertiaryContainer = MakkahDarkPrimaryContainer,
    onTertiaryContainer = MakkahDarkOnPrimaryContainer,
    background = MakkahDarkBg,
    onBackground = MakkahDarkOnBg,
    surface = MakkahDarkSurface,
    onSurface = MakkahDarkOnBg,
    surfaceVariant = MakkahDarkSurfaceVariant,
    onSurfaceVariant = MakkahDarkOnSurfaceVar,
    outline = MakkahDarkOutline,
    error = NightErrorCrimson
)

private val AndalusLightColorScheme = lightColorScheme(
    primary = AndalusLightPrimary,
    onPrimary = AndalusLightOnPrimary,
    primaryContainer = AndalusLightPrimaryContainer,
    onPrimaryContainer = AndalusLightOnPrimaryContainer,
    secondary = AndalusLightSecondary,
    onSecondary = AndalusLightOnSecondary,
    secondaryContainer = AndalusLightSecondaryContainer,
    onSecondaryContainer = AndalusLightOnSecondaryContainer,
    tertiary = AndalusLightPrimary,
    onTertiary = AndalusLightOnPrimary,
    tertiaryContainer = AndalusLightPrimaryContainer,
    onTertiaryContainer = AndalusLightOnPrimaryContainer,
    background = AndalusLightBg,
    onBackground = AndalusLightOnBg,
    surface = AndalusLightSurface,
    onSurface = AndalusLightOnBg,
    surfaceVariant = AndalusLightSurfaceVariant,
    onSurfaceVariant = AndalusLightOnSurfaceVar,
    outline = AndalusLightOutline,
    error = ErrorCrimson
)

private val AndalusDarkColorScheme = darkColorScheme(
    primary = AndalusDarkPrimary,
    onPrimary = AndalusDarkOnPrimary,
    primaryContainer = AndalusDarkPrimaryContainer,
    onPrimaryContainer = AndalusDarkOnPrimaryContainer,
    secondary = AndalusDarkSecondary,
    onSecondary = AndalusDarkOnSecondary,
    secondaryContainer = AndalusDarkSecondaryContainer,
    onSecondaryContainer = AndalusDarkOnSecondaryContainer,
    tertiary = AndalusDarkPrimary,
    onTertiary = AndalusDarkOnPrimary,
    tertiaryContainer = AndalusDarkPrimaryContainer,
    onTertiaryContainer = AndalusDarkOnPrimaryContainer,
    background = AndalusDarkBg,
    onBackground = AndalusDarkOnBg,
    surface = AndalusDarkSurface,
    onSurface = AndalusDarkOnBg,
    surfaceVariant = AndalusDarkSurfaceVariant,
    onSurfaceVariant = AndalusDarkOnSurfaceVar,
    outline = AndalusDarkOutline,
    error = NightErrorCrimson
)

private val MadinahLightColorScheme = lightColorScheme(
    primary = MadinahLightPrimary,
    onPrimary = MadinahLightOnPrimary,
    primaryContainer = MadinahLightPrimaryContainer,
    onPrimaryContainer = MadinahLightOnPrimaryContainer,
    secondary = MadinahLightSecondary,
    onSecondary = MadinahLightOnSecondary,
    secondaryContainer = MadinahLightSecondaryContainer,
    onSecondaryContainer = MadinahLightOnSecondaryContainer,
    tertiary = MadinahLightPrimary,
    onTertiary = MadinahLightOnPrimary,
    tertiaryContainer = MadinahLightPrimaryContainer,
    onTertiaryContainer = MadinahLightOnPrimaryContainer,
    background = MadinahLightBg,
    onBackground = MadinahLightOnBg,
    surface = MadinahLightSurface,
    onSurface = MadinahLightOnBg,
    surfaceVariant = MadinahLightSurfaceVariant,
    onSurfaceVariant = MadinahLightOnSurfaceVar,
    outline = MadinahLightOutline,
    error = ErrorCrimson
)

private val MadinahDarkColorScheme = darkColorScheme(
    primary = MadinahDarkPrimary,
    onPrimary = MadinahDarkOnPrimary,
    primaryContainer = MadinahDarkPrimaryContainer,
    onPrimaryContainer = MadinahDarkOnPrimaryContainer,
    secondary = MadinahDarkSecondary,
    onSecondary = MadinahDarkOnSecondary,
    secondaryContainer = MadinahDarkSecondaryContainer,
    onSecondaryContainer = MadinahDarkOnSecondaryContainer,
    tertiary = MadinahDarkPrimary,
    onTertiary = MadinahDarkOnPrimary,
    tertiaryContainer = MadinahDarkPrimaryContainer,
    onTertiaryContainer = MadinahDarkOnPrimaryContainer,
    background = MadinahDarkBg,
    onBackground = MadinahDarkOnBg,
    surface = MadinahDarkSurface,
    onSurface = MadinahDarkOnBg,
    surfaceVariant = MadinahDarkSurfaceVariant,
    onSurfaceVariant = MadinahDarkOnSurfaceVar,
    outline = MadinahDarkOutline,
    error = NightErrorCrimson
)

private val RoseLightColorScheme = lightColorScheme(
    primary = RoseLightPrimary,
    onPrimary = RoseLightOnPrimary,
    primaryContainer = RoseLightPrimaryContainer,
    onPrimaryContainer = RoseLightOnPrimaryContainer,
    secondary = RoseLightSecondary,
    onSecondary = RoseLightOnSecondary,
    secondaryContainer = RoseLightSecondaryContainer,
    onSecondaryContainer = RoseLightOnSecondaryContainer,
    tertiary = RoseLightPrimary,
    onTertiary = RoseLightOnPrimary,
    tertiaryContainer = RoseLightPrimaryContainer,
    onTertiaryContainer = RoseLightOnPrimaryContainer,
    background = RoseLightBg,
    onBackground = RoseLightOnBg,
    surface = RoseLightSurface,
    onSurface = RoseLightOnBg,
    surfaceVariant = RoseLightSurfaceVariant,
    onSurfaceVariant = RoseLightOnSurfaceVar,
    outline = RoseLightOutline,
    error = ErrorCrimson
)

private val RoseDarkColorScheme = darkColorScheme(
    primary = RoseDarkPrimary,
    onPrimary = RoseDarkOnPrimary,
    primaryContainer = RoseDarkPrimaryContainer,
    onPrimaryContainer = RoseDarkOnPrimaryContainer,
    secondary = RoseDarkSecondary,
    onSecondary = RoseDarkOnSecondary,
    secondaryContainer = RoseDarkSecondaryContainer,
    onSecondaryContainer = RoseDarkOnSecondaryContainer,
    tertiary = RoseDarkPrimary,
    onTertiary = RoseDarkOnPrimary,
    tertiaryContainer = RoseDarkPrimaryContainer,
    onTertiaryContainer = RoseDarkOnPrimaryContainer,
    background = RoseDarkBg,
    onBackground = RoseDarkOnBg,
    surface = RoseDarkSurface,
    onSurface = RoseDarkOnBg,
    surfaceVariant = RoseDarkSurfaceVariant,
    onSurfaceVariant = RoseDarkOnSurfaceVar,
    outline = RoseDarkOutline,
    error = NightErrorCrimson
)

private val OudLightColorScheme = lightColorScheme(
    primary = OudLightPrimary,
    onPrimary = OudLightOnPrimary,
    primaryContainer = OudLightPrimaryContainer,
    onPrimaryContainer = OudLightOnPrimaryContainer,
    secondary = OudLightSecondary,
    onSecondary = OudLightOnSecondary,
    secondaryContainer = OudLightSecondaryContainer,
    onSecondaryContainer = OudLightOnSecondaryContainer,
    tertiary = OudLightPrimary,
    onTertiary = OudLightOnPrimary,
    tertiaryContainer = OudLightPrimaryContainer,
    onTertiaryContainer = OudLightOnPrimaryContainer,
    background = OudLightBg,
    onBackground = OudLightOnBg,
    surface = OudLightSurface,
    onSurface = OudLightOnBg,
    surfaceVariant = OudLightSurfaceVariant,
    onSurfaceVariant = OudLightOnSurfaceVar,
    outline = OudLightOutline,
    error = ErrorCrimson
)

private val OudDarkColorScheme = darkColorScheme(
    primary = OudDarkPrimary,
    onPrimary = OudDarkOnPrimary,
    primaryContainer = OudDarkPrimaryContainer,
    onPrimaryContainer = OudDarkOnPrimaryContainer,
    secondary = OudDarkSecondary,
    onSecondary = OudDarkOnSecondary,
    secondaryContainer = OudDarkSecondaryContainer,
    onSecondaryContainer = OudDarkOnSecondaryContainer,
    tertiary = OudDarkPrimary,
    onTertiary = OudDarkOnPrimary,
    tertiaryContainer = OudDarkPrimaryContainer,
    onTertiaryContainer = OudDarkOnPrimaryContainer,
    background = OudDarkBg,
    onBackground = OudDarkOnBg,
    surface = OudDarkSurface,
    onSurface = OudDarkOnBg,
    surfaceVariant = OudDarkSurfaceVariant,
    onSurfaceVariant = OudDarkOnSurfaceVar,
    outline = OudDarkOutline,
    error = NightErrorCrimson
)

fun colorSchemeFor(palette: AppThemePalette, darkTheme: Boolean): ColorScheme = when (palette) {
    AppThemePalette.EMERALD_GOLD -> if (darkTheme) EmeraldDarkColorScheme else EmeraldLightColorScheme
    AppThemePalette.MAKKAH_NIGHT -> if (darkTheme) MakkahDarkColorScheme else MakkahLightColorScheme
    AppThemePalette.ANDALUSIAN_SAPPHIRE -> if (darkTheme) AndalusDarkColorScheme else AndalusLightColorScheme
    AppThemePalette.MADINAH_OLIVE -> if (darkTheme) MadinahDarkColorScheme else MadinahLightColorScheme
    AppThemePalette.DAMASCUS_ROSE -> if (darkTheme) RoseDarkColorScheme else RoseLightColorScheme
    AppThemePalette.DESERT_SAND -> if (darkTheme) OudDarkColorScheme else OudLightColorScheme
}

val AzkariShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp)
)

@Composable
fun AzkariTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    palette: AppThemePalette = AppThemePalette.EMERALD_GOLD,
    content: @Composable () -> Unit
) {
    val colorScheme = colorSchemeFor(palette, darkTheme)

    MaterialTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = AzkariShapes,
        content = content
    )
}
