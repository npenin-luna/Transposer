package studio.lunabee.app.transposer.app.ext

import studio.lunabee.app.transposer.data.Interval

val Interval.UiName: String
    get() = when(this) {
        Interval.PerfectFifth -> "Perfect Fifth"
        Interval.PerfectFourth -> "Perfect Fourth"
        Interval.Second.Major -> "Major Second"
        Interval.Second.Minor -> "Minor Second"
        Interval.Seventh.Major -> "Major Seventh"
        Interval.Seventh.Minor -> "Minor Seventh"
        Interval.Sixth.Major -> "Sixth Major"
        Interval.Sixth.Minor -> "Sixth Minor"
        Interval.Third.Major -> "Third Major"
        Interval.Third.Minor -> "Third Minor"
        Interval.Tritone -> "Tritone"
    }