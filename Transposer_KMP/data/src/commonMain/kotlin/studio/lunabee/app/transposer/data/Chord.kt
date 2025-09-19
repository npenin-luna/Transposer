package studio.lunabee.app.transposer.data

import studio.lunabee.app.transposer.data.ext.safeMod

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

            fun fromIntervals(intervals: List<Interval>): Denomination? =
                when {
                    intervals[0] == Interval.Third.Minor && intervals[1] == Interval.Third.Minor -> Diminished
                    intervals[0] == Interval.Third.Minor && intervals[1] == Interval.Third.Major -> Minor
                    intervals[0] == Interval.Third.Major && intervals[1] == Interval.Third.Minor -> Major
                    intervals[0] == Interval.Third.Major && intervals[1] == Interval.Third.Major -> Augmented
                    else -> null
                }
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

            fun fromNotes(notes: List<Note>): Modifier? {
                if (notes.getOrNull(3) == null) return null

                val interval = notes.first().interval(notes[3])

                return when (interval) {
                    Interval.Seventh.Major -> MajorSeventh
                    Interval.Seventh.Minor -> MinorSeventh
                    else -> null
                }
            }
        }
    }

    companion object {
        fun fromNotes(notes: List<Note>): Chord {
            val intervals = buildList {
                for (i in 0 until  notes.lastIndex) {
                    add(notes[i].interval(notes[i+1]))
                }
            }

            val denomination = Denomination.fromIntervals(intervals = intervals) ?: Denomination.Major
            // TODO: Check for multiple modifiers
            val modifiers = listOfNotNull(Modifier.fromNotes(notes = notes))

            return Chord(
                initialNote = notes.first(),
                denomination = denomination,
                modifiers = modifiers,
            )
        }
        fun fromDegree(
            degree: Int,
            scale: Scale,
        ) : Chord {
            val notes = buildList {
                val scaleNotes = scale.notes.dropLast(1)
                var currentIndex = degree - 1
                add(scaleNotes[currentIndex])
                (0 .. 2).forEach { _ ->
                    val index = (currentIndex + 2) safeMod scaleNotes.size
                    currentIndex = index
                    add(scale.notes[index])
                }
            }
            return fromNotes(notes = notes)
        }
    }
}
