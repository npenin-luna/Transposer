package studio.lunabee.app.transposer.core.ui.theme

import androidx.compose.ui.graphics.Color

val primaryContainerLight = Color(0xfff4eff4)
val primaryContentLight = Color(0xff626062)
val secondaryContainerLight = Color(0xffe8dfe8)
val secondaryContentLight = Color(0xff5d595d)
val accentContainerLight = Color(0xff8d5f8c)
val accentContentLight = Color(0xffe8dfe8)
val warningContainerLight = Color(0xfff7f4ab)
val warningContentLight = Color(0xff636244)
val errorContainerLight = Color(0xfff6bfc3)
val errorContentLight = Color(0xff624c4e)

val primaryContainerDark = Color(0xff0e0a0e)
val primaryContentDark = Color(0xffcfcecf)
val secondaryContainerDark = Color(0xff1c131c)
val secondaryContentDark = Color(0xffd2d0d2)
val accentContainerDark = Color(0xff8d5f8c)
val accentContentDark = Color(0xffe8dfe8)
val warningContainerDark = Color(0xffe7e701)
val warningContentDark = Color(0xff5c5c00)
val errorContainerDark = Color(0xff9f0406)
val errorContentDark = Color(0xffeccdcd)

interface CoreColorTheme {
    val primaryContainer: Color
    val primaryContent: Color
    val secondaryContainer: Color
    val secondaryContent: Color
    val accentContainer: Color
    val accentContent: Color
    val warningContainer: Color
    val warningContent: Color
    val errorContainer: Color
    val errorContent: Color
}

object CoreColorLightTheme : CoreColorTheme {
    override val primaryContainer: Color = primaryContainerLight
    override val primaryContent: Color = primaryContentLight
    override val secondaryContainer: Color = secondaryContainerLight
    override val secondaryContent: Color = secondaryContentLight
    override val accentContainer: Color = accentContainerLight
    override val accentContent: Color = accentContentLight
    override val warningContainer: Color = warningContainerLight
    override val warningContent: Color = warningContentLight
    override val errorContainer: Color = errorContainerLight
    override val errorContent: Color = errorContentLight
}

object CoreColorDarkTheme : CoreColorTheme {
    override val primaryContainer: Color = primaryContainerDark
    override val primaryContent: Color = primaryContentDark
    override val secondaryContainer: Color = secondaryContainerDark
    override val secondaryContent: Color = secondaryContentDark
    override val accentContainer: Color = accentContainerDark
    override val accentContent: Color = accentContentDark
    override val warningContainer: Color = warningContainerDark
    override val warningContent: Color = warningContentDark
    override val errorContainer: Color = errorContainerDark
    override val errorContent: Color = errorContentDark
}
