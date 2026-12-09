package com.mrmagnusneo.catlin.presentation.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import com.mrmagnusneo.catlin.R

private val CatlinFont = FontFamily(Font(R.font.roboto))
private val Default = Typography()
internal val CatlinTypography = Typography(
    headlineSmall = Default.headlineSmall.copy(fontFamily = CatlinFont),
    titleMedium = Default.titleMedium.copy(fontFamily = CatlinFont),
    bodyLarge = Default.bodyLarge.copy(fontFamily = CatlinFont),
    bodyMedium = Default.bodyMedium.copy(fontFamily = CatlinFont),
)
