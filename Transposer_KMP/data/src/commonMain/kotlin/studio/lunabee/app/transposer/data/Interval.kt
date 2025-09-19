package studio.lunabee.app.transposer.data

sealed interface Interval {
    // Distance in notes
    val distance: Int
    // Value in tones
    val value: Float

    sealed interface Second : Interval {
        override val distance: Int get() = 2

        data object Minor: Second {
            override val value: Float = 0.5f
        }

        data object Major: Second {
            override val value: Float = 1f
        }
    }

    sealed interface Third : Interval {
        override val distance: Int get() = 3

        data object Minor: Third {
            override val value: Float = 1.5f
        }

        data object Major: Third {
            override val value: Float = 2f
        }
    }

    data object PerfectFourth : Interval {
        override val distance: Int = 4
        override val value: Float = 2.5f
    }

    data object Tritone : Interval {
        // TODO: Eventually goes in a distance of 4
        override val distance: Int = 5
        override val value: Float = 3f
    }

    data object PerfectFifth : Interval {
        override val distance: Int = 5
        override val value: Float = 3.5f
    }

    sealed interface Sixth : Interval {
        override val distance: Int get() = 6

        data object Minor : Sixth {
            override val value: Float = 4f
        }

        data object Major : Sixth {
            override val value: Float = 4.5f
        }
    }

    sealed interface Seventh : Interval {
        override val distance: Int get() = 7

        data object Minor : Seventh {
            override val value: Float = 5f
        }

        data object Major : Seventh {
            override val value: Float = 5.5f
        }
    }

    companion object {
        val OrderedInterval = listOf(
            Second.Minor,
            Second.Major,
            Third.Minor,
            Third.Major,
            PerfectFourth,
            Tritone,
            PerfectFifth,
            Sixth.Minor,
            Sixth.Major,
            Seventh.Minor,
            Seventh.Major,
        )
    }
}