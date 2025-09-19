package studio.lunabee.app.transposer.app.ext

import studio.lunabee.app.transposer.data.ScaleTransformation

val ScaleTransformation.UiName: String
    get() = when(this) {
        ScaleTransformation.MajorBlues -> "Major Blues"
        ScaleTransformation.MajorPentatonic -> "Major Pentatonic"
        ScaleTransformation.MinorBlues -> "Minor Blues"
        ScaleTransformation.MinorPentatonic -> "Minor Pentatonic"
    }