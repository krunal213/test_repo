package com.app.bhangarwale

import adminpanel.shared.generated.resources.Res
import adminpanel.shared.generated.resources.roboto_bold
import adminpanel.shared.generated.resources.roboto_medium
import adminpanel.shared.generated.resources.roboto_regular
import adminpanel.shared.generated.resources.roboto_semibold
import androidx.compose.material3.Typography
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.window.core.layout.WindowSizeClass
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import org.jetbrains.compose.resources.Font
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/* =========================================================
 *  COLOURS: exported from Material Theme Builder
 *  (source = The Bhangarwale logo image, standard settings).
 *  Copied exactly from the export's Color.kt (standard contrast).
 *  Same values for the admin panel and the customer app.
 *  Screens should only use MaterialTheme.colorScheme roles.
 * ========================================================= */

private val LightColors = lightColorScheme(
    primary = Color(0xFF4C662B),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFCDEDA3),
    onPrimaryContainer = Color(0xFF354E16),
    secondary = Color(0xFF586249),
    onSecondary = Color(0xFFFFFFFF),
    secondaryContainer = Color(0xFFDCE7C8),
    onSecondaryContainer = Color(0xFF404A33),
    tertiary = Color(0xFF386663),
    onTertiary = Color(0xFFFFFFFF),
    tertiaryContainer = Color(0xFFBCECE7),
    onTertiaryContainer = Color(0xFF1F4E4B),
    error = Color(0xFFBA1A1A),
    onError = Color(0xFFFFFFFF),
    errorContainer = Color(0xFFFFDAD6),
    onErrorContainer = Color(0xFF93000A),
    background = Color(0xFFF9FAEF),
    onBackground = Color(0xFF1A1C16),
    surface = Color(0xFFF9FAEF),
    onSurface = Color(0xFF1A1C16),
    surfaceVariant = Color(0xFFE1E4D5),
    onSurfaceVariant = Color(0xFF44483D),
    outline = Color(0xFF75796C),
    outlineVariant = Color(0xFFC5C8BA),
    scrim = Color(0xFF000000),
    inverseSurface = Color(0xFF2F312A),
    inverseOnSurface = Color(0xFFF1F2E6),
    inversePrimary = Color(0xFFB1D18A),
    surfaceDim = Color(0xFFDADBD0),
    surfaceBright = Color(0xFFF9FAEF),
    surfaceContainerLowest = Color(0xFFFFFFFF),
    surfaceContainerLow = Color(0xFFF3F4E9),
    surfaceContainer = Color(0xFFEEEFE3),
    surfaceContainerHigh = Color(0xFFE8E9DE),
    surfaceContainerHighest = Color(0xFFE2E3D8),
)

private val DarkColors = darkColorScheme(
    primary = Color(0xFFB1D18A),
    onPrimary = Color(0xFF1F3701),
    primaryContainer = Color(0xFF354E16),
    onPrimaryContainer = Color(0xFFCDEDA3),
    secondary = Color(0xFFBFCBAD),
    onSecondary = Color(0xFF2A331E),
    secondaryContainer = Color(0xFF404A33),
    onSecondaryContainer = Color(0xFFDCE7C8),
    tertiary = Color(0xFFA0D0CB),
    onTertiary = Color(0xFF003735),
    tertiaryContainer = Color(0xFF1F4E4B),
    onTertiaryContainer = Color(0xFFBCECE7),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = Color(0xFF12140E),
    onBackground = Color(0xFFE2E3D8),
    surface = Color(0xFF12140E),
    onSurface = Color(0xFFE2E3D8),
    surfaceVariant = Color(0xFF44483D),
    onSurfaceVariant = Color(0xFFC5C8BA),
    outline = Color(0xFF8F9285),
    outlineVariant = Color(0xFF44483D),
    scrim = Color(0xFF000000),
    inverseSurface = Color(0xFFE2E3D8),
    inverseOnSurface = Color(0xFF2F312A),
    inversePrimary = Color(0xFF4C662B),
    surfaceDim = Color(0xFF12140E),
    surfaceBright = Color(0xFF383A32),
    surfaceContainerLowest = Color(0xFF0C0F09),
    surfaceContainerLow = Color(0xFF1A1C16),
    surfaceContainer = Color(0xFF1E201A),
    surfaceContainerHigh = Color(0xFF282B24),
    surfaceContainerHighest = Color(0xFF33362E),
)

/* ---------------------------------------------------------
 *  Status chip colours: container (background) + content (text)
 *  Material has no amber / orange / blue roles, so each chip keeps
 *  its own light and dark pair. Light = the values used before.
 *  Dark = dark container + light text (like Material's dark roles).
 * --------------------------------------------------------- */

/** true inside BhangarwaleTheme when the dark colours are used. */
val LocalDarkTheme = staticCompositionLocalOf { false }

/** One chip's colours for light and dark theme. */
class ChipColors(
    private val lightContainer: Color,
    private val lightContent: Color,
    private val darkContainer: Color,
    private val darkContent: Color,
) {
    val container: Color
        @Composable get() = if (LocalDarkTheme.current) darkContainer else lightContainer
    val content: Color
        @Composable get() = if (LocalDarkTheme.current) darkContent else lightContent
}

enum class StatusColors(private val chip: ChipColors) {
    Active(ChipColors(Color(0xFFDAE7CA), Color(0xFF3F4A35), Color(0xFF404A33), Color(0xFFDCE7C8))),
    Pending(ChipColors(Color(0xFFFFEFD6), Color(0xFF7A5900), Color(0xFF5C4300), Color(0xFFFFDEA6))),
    Inactive(ChipColors(Color(0xFFFFDAD6), Color(0xFF93000A), Color(0xFF93000A), Color(0xFFFFDAD6))),
    PriceUp(ChipColors(Color(0xFFDAE7CA), Color(0xFF3F4A35), Color(0xFF404A33), Color(0xFFDCE7C8))),
    PriceDown(ChipColors(Color(0xFFFFEBDD), Color(0xFFB4530B), Color(0xFF6E3500), Color(0xFFFFDBC8)));

    val container: Color @Composable get() = chip.container
    val content: Color @Composable get() = chip.content
}

enum class CategoryStatusColors(private val chip: ChipColors) {
    Active(ChipColors(Color(0xFFDAE7CA), Color(0xFF3F4A35), Color(0xFF404A33), Color(0xFFDCE7C8))),
    Hidden(ChipColors(Color(0xFFE1E4D9), Color(0xFF44483E), Color(0xFF33362E), Color(0xFFC5C8BA)));

    val container: Color @Composable get() = chip.container
    val content: Color @Composable get() = chip.content
}

/* =========================================================
 *  FONT: Roboto, same as the customer app.
 *  The customer app uses the phone's system font (Roboto on Android).
 *  A browser can't give Compose its system fonts, so the admin panel
 *  bundles Roboto itself. Type scale = Material 3 default, like the app.
 * ========================================================= */

@Composable
private fun roboto() = FontFamily(
    Font(Res.font.roboto_regular, FontWeight.Normal),
    Font(Res.font.roboto_medium, FontWeight.Medium),
    Font(Res.font.roboto_semibold, FontWeight.SemiBold),
    Font(Res.font.roboto_bold, FontWeight.Bold),
)

/** Material 3 default sizes, every style set to Roboto. */
@Composable
private fun bhangarwaleTypography(): Typography {
    val family = roboto()
    fun TextStyle.r() = copy(fontFamily = family)
    val d = Typography()
    return Typography(
        displayLarge = d.displayLarge.r(),
        displayMedium = d.displayMedium.r(),
        displaySmall = d.displaySmall.r(),
        headlineLarge = d.headlineLarge.r(),
        headlineMedium = d.headlineMedium.r(),
        headlineSmall = d.headlineSmall.r(),
        titleLarge = d.titleLarge.r(),
        titleMedium = d.titleMedium.r(),
        titleSmall = d.titleSmall.r(),
        bodyLarge = d.bodyLarge.r(),
        bodyMedium = d.bodyMedium.r(),
        bodySmall = d.bodySmall.r(),
        labelLarge = d.labelLarge.r(),
        labelMedium = d.labelMedium.r(),
        labelSmall = d.labelSmall.r(),
    )
}

/* =========================================================
 *  SHAPES (corner radius used by Material components)
 * ========================================================= */

private val BhangarwaleShapes = Shapes(
    extraSmall = RoundedCornerShape(6.dp),    // small chips
    small = RoundedCornerShape(10.dp),        // text fields, menus
    medium = RoundedCornerShape(16.dp),       // cards
    large = RoundedCornerShape(20.dp),        // table card, drawer items
    extraLarge = RoundedCornerShape(28.dp),   // dialogs, search bar
)

/* =========================================================
 *  THEME
 *  Follows the computer's / phone's light or dark setting.
 * ========================================================= */

@Composable
fun BhangarwaleTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    // LocalDarkTheme lets the status chips pick their dark colours too
    val isCompact = !currentWindowAdaptiveInfoV2().windowSizeClass
        .isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND)
    CompositionLocalProvider(LocalDarkTheme provides darkTheme) {
        MaterialTheme(
            colorScheme = if (darkTheme) DarkColors else LightColors,
            // Roboto on phone screens only; laptop / tablet keep the default font
            typography = if (isCompact) bhangarwaleTypography() else Typography(),
            shapes = BhangarwaleShapes,
            content = content,
        )
    }
}