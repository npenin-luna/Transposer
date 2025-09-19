package studio.lunabee.app.transposer.data

data class Chord(
    val initialNote: Note,
    val denomination: Denomination,
    val modifiers: List<Modifier>
) {
    var notes: List<Note>
        private set

    init {
        notes = denomination.buildBaseNotes(initialNote = initialNote)
        modifiers.forEach { modifier ->
            notes = modifier.apply(notes = notes)
        }
    }

    sealed interface Denomination {
        fun buildBaseNotes(initialNote: Note): List<Note>

        data object Major : Denomination {
            override fun buildBaseNotes(initialNote: Note): List<Note> {
                val third = initialNote + Interval.Third.Major
                val fifth = third + Interval.Third.Minor

                return listOf(
                    initialNote,
                    third,
                    fifth,
                )
            }
        }

        data object Minor : Denomination {
            override fun buildBaseNotes(initialNote: Note): List<Note> {
                val third = initialNote + Interval.Third.Minor
                val fifth = third + Interval.Third.Major

                return listOf(
                    initialNote,
                    third,
                    fifth,
                )
            }
        }

        data object Diminished : Denomination {
            override fun buildBaseNotes(initialNote: Note): List<Note> {
                val third = initialNote + Interval.Third.Minor
                val fifth = third + Interval.Third.Minor

                return listOf(
                    initialNote,
                    third,
                    fifth,
                )
            }
        }

        data object Augmented : Denomination {
            override fun buildBaseNotes(initialNote: Note): List<Note> {
                val third = initialNote + Interval.Third.Major
                val fifth = third + Interval.Third.Major

                return listOf(
                    initialNote,
                    third,
                    fifth,
                )
            }
        }

        companion object {
            val All = listOf(
                Diminished,
                Minor,
                Major,
                Augmented,
            )
        }
    }

    sealed interface Modifier {
        fun apply(notes: List<Note>): List<Note>

        data object MinorSeventh : Modifier {
            override fun apply(notes: List<Note>): List<Note> {
                if (notes.isEmpty()) return notes
                val minorSeventh = notes.first() + Interval.Seventh.Minor
                return notes + minorSeventh
            }
        }

        data object MajorSeventh : Modifier {
            override fun apply(notes: List<Note>): List<Note> {
                if (notes.isEmpty()) return notes
                val majorSeventh = notes.first() + Interval.Seventh.Major
                return notes + majorSeventh
            }
        }

        companion object {
            val All = listOf(
                MinorSeventh,
                MajorSeventh,
            )
        }
    }
}
