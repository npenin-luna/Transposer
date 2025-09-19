package studio.lunabee.app.transposer.core.ui.theme

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/*
Here you can declare your font family:
private val MyAppFontFamily: FontFamily = FontFamily(
    Font(CoreFont.regular, FontWeight.Normal),
)
*/

object CoreTypography {
    val headline: TextStyle = TextStyle(
        fontSize = 64.sp,
        fontWeight = FontWeight.ExtraBold,
    )

    val smallHeadline: TextStyle = TextStyle(
        fontSize = 42.sp,
        fontWeight = FontWeight.ExtraBold,
    )

    val title: TextStyle = TextStyle(
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
    )

    val subTitle: TextStyle = TextStyle(
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
    )

    val body: TextStyle = TextStyle(
        fontSize = 14.sp,
        fontWeight = FontWeight.Normal,
    )

    val bodyLarge: TextStyle = TextStyle(
        fontSize = 17.sp,
        fontWeight = FontWeight.Normal,
    )
}
