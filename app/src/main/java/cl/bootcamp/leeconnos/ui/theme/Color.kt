package cl.bootcamp.leeconnos.ui.theme

import androidx.compose.ui.graphics.Color


//Primitivos

//brand
val brandPrimary = Color(0xFF6200EE)
val brandPrimaryBasic = Color(0xFF5900D9)
val brandPrimarySoft = Color(0xFF8133F1)
val brandPrimarySoftLight = Color(0xFF9654F4)
val brandPrimaryLight = Color(0xFFCEB0FA)
val brandPrimaryLighter = Color(0xFFEFE6FD)
val brandPrimaryDark = Color(0xFF4600A9)
val brandPrimaryDarker = Color(0xFF360083)
val brandSecondary = Color(0xFFFFB400)
val brandSecondaryLight = Color(0xFFFFE8B0)
val brandSecondaryLighter = Color(0xFFFFF8E6)
val brandSecondaryDark = Color(0xFFB58000)
val brandSecondaryDarker = Color(0xFF6B4C00)
val brandTertiary = Color(0xFF10C9CB)
val brandTertiaryBasic = Color(0xFF0FB7B9)
val brandTertiaryLight = Color(0xFFB5EEEF)
val brandTertiaryLighter = Color(0xFFE7FAFA)
val brandTertiaryDark = Color(0xFF0B8F90)
val brandTertiaryDarker = Color(0xFF096F70)
val brandNeutral = Color(0xFF303030)
val brandNeutralLight = Color(0xFFC4C4C4)
val brandNeutral700 = Color(0xFF535353)

//success
val successPrimary = Color(0xFF42CB10)
val successPrimaryLight = Color(0xFFA8E791)
val successPrimaryLighter = Color(0xFFECFAE7)
val successPrimaryDark = Color(0xFF2F900B)

//error
val errorPrimary = Color(0xFFD92929)
val errorPrimaryLight = Color(0xFFEE9D9D)
val errorPrimaryLightBg = Color(0xFFFFF7F7)
val errorPrimaryDark = Color(0xFF9A1D1D)

//warning
val warningPrimary = Color(0xFFFFE100)
val warningPrimaryLight = Color(0xFFFFF6B0)
val warningPrimaryDark = Color(0xFFE8CD00)

//info
val infoPrimary = Color(0xFF0D6FF0)
val infoPrimaryLight = Color(0xFF90BDF8)
val infoPrimaryLighter = Color(0xFFE7F1FE)
val infoPrimaryDark = Color(0xFF073D84)

//bg
val bgPrimaryWhite = Color(0xFFF6F6F6)
val bgPrimaryWhiteAccent = Color(0xFFFFFFFF)
val bgPrimaryDark = Color(0xFF141414)

//Corazón Lista deseados
val heartWishlist = Color(0xFFD92929)

val bgIconoCerrarDialogoGeneros = Color(0xFF8A60C5)

val brandNeutral600 = Color(0xFF666666)
val brandBlack = Color(0xFF000000)
val brandNeutral500 = Color(0xFF7B7B7B)

//elevation y surfaces
object AppOpacidades {
    const val elevation30 = 0.30f
    const val elevation15 = 0.15f
    const val elevation10 = 0.10f
    const val surfacesWhite60 = 0.60f
}

data class ExtendedColors(
    val success: Color,
    val successContainer: Color,
    val onSuccessContainer: Color,

    val warning: Color,
    val warningContainer: Color,
    val onWarningContainer: Color,

    val info: Color,
    val infoContainer: Color,
    val onInfoContainer: Color,

    val elevationBase: Color,

    val wishlistHeart: Color,

    val bgBannerComunidad: Color,
    val onBgBannerComunidad: Color,

    val bgIconoCerrarDialogoGeneros: Color,

    val gradienteCalificacionResenaArriba: Color,
    val gradienteCalificacionResenaAbajo: Color,

    val gradienteBordeExtremo: Color,
    val gradienteBordeCentro: Color
)







