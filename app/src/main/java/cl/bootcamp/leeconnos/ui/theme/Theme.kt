package cl.bootcamp.leeconnos.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext

private val LightColorScheme = lightColorScheme(
    primary = brandPrimary,
    onPrimary = bgPrimaryWhiteAccent,
    primaryContainer = brandPrimaryLighter,
    onPrimaryContainer = brandPrimaryDarker,

    secondary = brandSecondary,
    onSecondary = brandNeutral,
    secondaryContainer = brandSecondaryLighter,
    onSecondaryContainer = brandSecondaryDarker,

    tertiary = brandTertiary,
    onTertiary = bgPrimaryWhiteAccent,
    tertiaryContainer = brandTertiaryLighter,
    onTertiaryContainer = brandTertiaryDarker,

    error = errorPrimary,
    onError = bgPrimaryWhiteAccent,
    errorContainer = errorPrimaryLightBg,
    onErrorContainer = errorPrimaryDark,

    background = bgPrimaryWhiteAccent,
    onBackground = brandNeutral,

    surface = bgPrimaryWhiteAccent,
    onSurface = brandNeutral,

    surfaceVariant = brandNeutralLight,
    onSurfaceVariant = brandNeutral700,
    outline = brandNeutralLight,
)

val LightExtendedColors = ExtendedColors(
    success = successPrimary,
    successContainer = successPrimaryLighter,
    onSuccessContainer = successPrimaryDark,

    warning = warningPrimary,
    warningContainer = warningPrimaryLight,
    onWarningContainer = warningPrimaryDark,

    info = infoPrimary,
    infoContainer = infoPrimaryLighter,
    onInfoContainer = infoPrimaryDark,

    elevationBase = bgPrimaryDark
)

private val DarkColorScheme = darkColorScheme(
    primary = brandPrimaryLight,
    onPrimary = brandPrimaryDarker,
    primaryContainer = brandPrimaryDark,
    onPrimaryContainer = brandPrimaryLighter,

    secondary = brandSecondaryLight,
    onSecondary = brandSecondaryDarker,
    secondaryContainer = brandSecondaryDark,
    onSecondaryContainer = brandSecondaryLighter,

    tertiary = brandTertiaryLight,
    onTertiary = brandTertiaryDarker,
    tertiaryContainer = brandTertiaryDark,
    onTertiaryContainer = brandTertiaryLighter,

    error = errorPrimaryLight,
    onError = errorPrimaryDark,
    errorContainer = errorPrimaryDark,
    onErrorContainer = errorPrimaryLightBg,

    background = bgPrimaryDark,
    onBackground = bgPrimaryWhite,

    surface = bgPrimaryDark,
    onSurface = bgPrimaryWhite,

    surfaceVariant = brandNeutral,
    onSurfaceVariant = brandNeutralLight,
    outline = brandNeutral
)

val DarkExtendedColors = ExtendedColors(
    success = successPrimaryLight,
    successContainer = successPrimaryDark,
    onSuccessContainer = successPrimaryLighter,

    warning = warningPrimaryLight,
    warningContainer = brandNeutral,
    onWarningContainer = warningPrimaryLight,

    info = infoPrimaryLight,
    infoContainer = infoPrimaryDark,
    onInfoContainer = infoPrimaryLighter,

    elevationBase = bgPrimaryDark //o cambiarlo por Color.Black si no da buen contraste
)

val LocalExtendedColors = staticCompositionLocalOf { LightExtendedColors }

@Composable
fun LeeConNosTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    //Esto para llamar a colores fuera del tema como los de info o success
    CompositionLocalProvider(LocalExtendedColors provides extendedColors) {

        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = Shapes,
            content = content
        )
    }
}