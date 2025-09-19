package studio.lunabee.app.transposer.app.destination.transpose.composable

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class BoxedItemMode {
    Single,
    Top,
    Bottom,
    Body;

    fun shape(): Shape =
        when (this) {
            Single -> RoundedCornerShape(
                topStart = BigCorner,
                topEnd = BigCorner,
                bottomEnd = BigCorner,
                bottomStart = BigCorner
            )

            Top -> RoundedCornerShape(
                topStart = BigCorner,
                topEnd = BigCorner,
                bottomEnd = SmallCorner,
                bottomStart = SmallCorner
            )

            Bottom -> RoundedCornerShape(
                topStart = SmallCorner,
                topEnd = SmallCorner,
                bottomEnd = BigCorner,
                bottomStart = BigCorner
            )

            Body -> RoundedCornerShape(
                topStart = SmallCorner,
                topEnd = SmallCorner,
                bottomEnd = SmallCorner,
                bottomStart = SmallCorner
            )
        }

    companion object Companion {
        fun fromList(
            index: Int,
            list: List<Any>,
        ): BoxedItemMode =
            when {
                index == 0 && list.size == 1 -> Single
                index == 0 -> Top
                index == list.lastIndex -> Bottom
                else -> Body
            }

        private val BigCorner: Dp = 12.dp
        private val SmallCorner: Dp = 5.dp
    }
}