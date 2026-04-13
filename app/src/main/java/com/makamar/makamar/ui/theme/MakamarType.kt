package com.makamar.makamar.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import com.makamar.makamar.R

val LocalMakamarTypography = staticCompositionLocalOf<Typography> { error("Cannot provide Typography") }
private val manropeFamily = FontFamily(
    Font(R.font.manrope_light, FontWeight.Light),
    Font(R.font.manrope_extralight, FontWeight.ExtraLight),
    Font(R.font.manrope_regular, FontWeight.Normal),
    Font(R.font.manrope_medium, FontWeight.Medium),
    Font(R.font.manrope_semibold, FontWeight.SemiBold),
    Font(R.font.manrope_bold, FontWeight.Bold),
    Font(R.font.manrope_extrabold, FontWeight.ExtraBold)
)
private val base = Typography()

val MakamarTypography = Typography(
    displayLarge = base.displayLarge.copy(fontFamily = manropeFamily),
    displayMedium = base.displayMedium.copy(fontFamily = manropeFamily),
    displaySmall = base.displaySmall.copy(fontFamily = manropeFamily),
    headlineLarge = base.headlineLarge.copy(fontFamily = manropeFamily),
    headlineMedium = base.headlineMedium.copy(fontFamily = manropeFamily),
    headlineSmall = base.headlineSmall.copy(fontFamily = manropeFamily),
    titleLarge = base.titleLarge.copy(fontFamily = manropeFamily),
    titleMedium = base.titleMedium.copy(fontFamily = manropeFamily),
    titleSmall = base.titleSmall.copy(fontFamily = manropeFamily),
    bodyLarge = base.bodyLarge.copy(fontFamily = manropeFamily),
    bodyMedium = base.bodyMedium.copy(fontFamily = manropeFamily),
    bodySmall = base.bodySmall.copy(fontFamily = manropeFamily),
    labelLarge = base.labelLarge.copy(fontFamily = manropeFamily),
    labelMedium = base.labelMedium.copy(fontFamily = manropeFamily),
    labelSmall = base.labelSmall.copy(fontFamily = manropeFamily)
)