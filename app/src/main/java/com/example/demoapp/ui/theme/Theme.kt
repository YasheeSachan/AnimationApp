package com.example.demoapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalConfiguration
import com.example.demoapp.utils.Constants.WIDTH_FOUR_EIGHTY
import com.example.demoapp.utils.Constants.WIDTH_FOUR_EIGHTY_ONE
import com.example.demoapp.utils.Constants.WIDTH_ONE_SIXTY
import com.example.demoapp.utils.Constants.WIDTH_ONE_SIXTY_ONE
import com.example.demoapp.utils.Constants.WIDTH_SIX_FORTY
import com.example.demoapp.utils.Constants.WIDTH_THREE_TWENTY
import com.example.demoapp.utils.Constants.WIDTH_THREE_TWENTY_ONE
import com.example.demoapp.utils.Constants.WIDTH_TWO_FORTY
import com.example.demoapp.utils.Constants.WIDTH_TWO_FORTY_ONE

//Dark theme color palette
private val DarkColorPalette = darkColorScheme(
    primary = Lavender,
    secondary = PurpleGrey,
    tertiary = RosePink
)

//Light theme color palette
private val LightColorPalette = lightColorScheme(
    primary = DaisyBush,
    secondary = PurpleGreyDark,
    tertiary = RustyPink
)

@Composable
fun ProvideDimens(
    dimensions: Dimensions,
    fontSizes: FontSize,
    content: @Composable () -> Unit
) {
    val dimensionSet = remember { dimensions }
    val fontSizeSet = remember { fontSizes }
    CompositionLocalProvider(LocalAppDimens provides dimensionSet, LocalAppFontSizes provides fontSizeSet, content = content)
}

private val LocalAppDimens = staticCompositionLocalOf {
    dimen_mdpi
}

private val LocalAppFontSizes = staticCompositionLocalOf {
    font_size_mdpi
}

@Composable
fun DemoAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {

    //maintaining color theme as per dark or light mode of phone
    val colorScheme = if (darkTheme) {
        DarkColorPalette
    } else {
        LightColorPalette
    }

    //dynamic theme support
    val configuration = LocalConfiguration.current
    var dimensions = dimen_mdpi
    var fontSize = font_size_mdpi
    var typography = neoTypographyMDPI

    if (configuration.screenWidthDp <= WIDTH_ONE_SIXTY) {
        dimensions = dimen_mdpi
        fontSize = font_size_mdpi
        typography = neoTypographyMDPI
    } else if (configuration.screenWidthDp in (WIDTH_ONE_SIXTY_ONE..WIDTH_TWO_FORTY)) {
        dimensions = dimen_hdpi
        fontSize = font_size_hdpi
        typography = neoTypographyHDPI
    } else if (configuration.screenWidthDp in (WIDTH_TWO_FORTY_ONE..WIDTH_THREE_TWENTY)) {
        dimensions = dimen_xhdpi
        fontSize = font_size_xhdpi
        typography = neoTypographyXHDPI
    } else if (configuration.screenWidthDp in (WIDTH_THREE_TWENTY_ONE..WIDTH_FOUR_EIGHTY)) {
        dimensions = dimen_xxhdpi
        fontSize = font_size_xxhdpi
        typography = neoTypographyXXHDPI
    } else if (configuration.screenWidthDp in (WIDTH_FOUR_EIGHTY_ONE..WIDTH_SIX_FORTY)){
        dimensions = dimen_xxxhdpi
        fontSize = font_size_xxxhdpi
        typography = neoTypographyXXXHDPI
    } else if(configuration.screenWidthDp >= WIDTH_SIX_FORTY){
        dimensions = dimen_4xhdpi
        fontSize = font_size_4xhdpi
        typography = neoTypography4xHDPI
    }

    ProvideDimens(
        dimensions = dimensions,
        fontSizes = fontSize
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            content = content
        )
    }
}

object DemoAppTheme {

    val dimens: Dimensions
        @Composable
        get() = LocalAppDimens.current

    val colors: ColorScheme
        @Composable
        get() = MaterialTheme.colorScheme

    val fontSizes: FontSize
        @Composable
        get() = LocalAppFontSizes.current
}

val Dimens: Dimensions
    @Composable
    get() = DemoAppTheme.dimens