package cl.bootcamp.leeconnos.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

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

    elevationBase = bgPrimaryDark,

    wishlistHeart = heartWishlist,
    bgBannerComunidad = brandPrimaryDark,
    onBgBannerComunidad = bgPrimaryWhiteAccent,

    bgIconoCerrarDialogoGeneros = bgIconoCerrarDialogoGeneros,

    gradienteCalificacionResenaArriba = brandNeutral600,
    gradienteCalificacionResenaAbajo = brandBlack,
    gradienteBordeExtremo = bgPrimaryWhiteAccent,
    gradienteBordeCentro = brandNeutral500,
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

    elevationBase = bgPrimaryDark,

    wishlistHeart = heartWishlist,

    bgBannerComunidad = brandPrimaryDark,
    onBgBannerComunidad = bgPrimaryWhite,

    bgIconoCerrarDialogoGeneros = brandPrimaryDark,

    gradienteCalificacionResenaArriba = brandNeutralLight,
    gradienteCalificacionResenaAbajo = bgPrimaryWhiteAccent,
    gradienteBordeExtremo = brandNeutral,
    gradienteBordeCentro = brandNeutralLight,
)

val LocalExtendedColors = staticCompositionLocalOf { LightExtendedColors }

@Composable
fun LeeConNosTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    //Esto es para que el color de los botones de navegación del sistema operativo se adapten al tema elegido
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            val controller = WindowCompat.getInsetsController(window, view)
            controller.isAppearanceLightStatusBars = !darkTheme
            controller.isAppearanceLightNavigationBars = !darkTheme
        }
    }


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