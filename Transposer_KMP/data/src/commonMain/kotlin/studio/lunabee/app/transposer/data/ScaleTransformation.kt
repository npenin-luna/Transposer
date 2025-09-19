package studio.lunabee.app.transposer.data

sealed interface ScaleTransformation {
    fun transform(tonic: Note): List<Note>

    data object MajorPentatonic : ScaleTransformation {
        override fun transform(tonic: Note): List<Note> =
            listOf(
                tonic,
                tonic + Interval.Second.Major,
                tonic + Interval.Third.Major,
                tonic + Interval.PerfectFifth,
                tonic + Interval.Sixth.Major,
            )
    }

    data object MajorBlues : ScaleTransformation {
        override fun transform(tonic: Note): List<Note> =
            listOf(
                tonic,
                tonic + Interval.Second.Major,
                tonic + Interval.Third.Minor,
                tonic + Interval.Third.Major,
                tonic + Interval.PerfectFifth,
                tonic + Interval.Sixth.Major,
            )
    }

    data object MinorPentatonic : ScaleTransformation {
        override fun transform(tonic: Note): List<Note> = listOf(
            tonic,
            tonic + Interval.Third.Minor,
            tonic + Interval.PerfectFourth,
            tonic + Interval.PerfectFifth,
            tonic + Interval.Seventh.Minor,
        )
    }

    data object MinorBlues : ScaleTransformation {
        override fun transform(tonic: Note): List<Note> = listOf(
            tonic,
            tonic + Interval.Third.Minor,
            tonic + Interval.PerfectFourth,
            tonic + Interval.Tritone,
            tonic + Interval.PerfectFifth,
            tonic + Interval.Seventh.Minor,
        )
    }

    companion object {
        val All = listOf(
            MajorPentatonic,
            MajorBlues,
            MinorPentatonic,
            MinorBlues,
        )
    }
}