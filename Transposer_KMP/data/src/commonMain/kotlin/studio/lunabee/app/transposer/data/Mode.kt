package studio.lunabee.app.transposer.data

sealed interface Mode {
    val steps: List<Interval>

    data object Ionian : Mode {
        override val steps: List<Interval> = listOf(
            Interval.Second.Major,
            Interval.Second.Major,
            Interval.Second.Minor,
            Interval.Second.Major,
            Interval.Second.Major,
            Interval.Second.Major,
            Interval.Second.Minor,
        )
    }

    data object Dorian : Mode {
        override val steps: List<Interval> = listOf(
            Interval.Second.Major,
            Interval.Second.Minor,
            Interval.Second.Major,
            Interval.Second.Major,
            Interval.Second.Major,
            Interval.Second.Minor,
            Interval.Second.Major,
        )
    }

    data object Phrygian : Mode {
        override val steps: List<Interval> = listOf(
            Interval.Second.Minor,
            Interval.Second.Major,
            Interval.Second.Major,
            Interval.Second.Major,
            Interval.Second.Minor,
            Interval.Second.Major,
            Interval.Second.Major,
        )
    }

    data object Lydian : Mode {
        override val steps: List<Interval> = listOf(
            Interval.Second.Major,
            Interval.Second.Major,
            Interval.Second.Major,
            Interval.Second.Minor,
            Interval.Second.Major,
            Interval.Second.Major,
            Interval.Second.Minor,
        )
    }

    data object Mixolydian : Mode {
        override val steps: List<Interval> = listOf(
            Interval.Second.Major,
            Interval.Second.Major,
            Interval.Second.Minor,
            Interval.Second.Major,
            Interval.Second.Major,
            Interval.Second.Minor,
            Interval.Second.Major,
        )
    }

    data object Aeolian : Mode {
        override val steps: List<Interval> = listOf(
            Interval.Second.Major,
            Interval.Second.Minor,
            Interval.Second.Major,
            Interval.Second.Major,
            Interval.Second.Minor,
            Interval.Second.Major,
            Interval.Second.Major,
        )
    }

    data object Locrian : Mode {
        override val steps: List<Interval> = listOf(
            Interval.Second.Minor,
            Interval.Second.Major,
            Interval.Second.Major,
            Interval.Second.Minor,
            Interval.Second.Major,
            Interval.Second.Major,
            Interval.Second.Major,
        )
    }

    companion object {
        val Major = Ionian
        val Minor = Aeolian

        val OrderedModes: List<Mode> = listOf(
            Ionian,
            Dorian,
            Phrygian,
            Lydian,
            Mixolydian,
            Aeolian,
            Locrian,
        )
    }
}