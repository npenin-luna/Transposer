package studio.lunabee.app.transposer.data

sealed interface Note {
    val name: String
    val alteration: Alteration?

    fun withAlteration(
        alteration: Alteration?
    ): Note

    data class C(
        override val alteration: Alteration? = null
    ) : Note {
        override val name: String = "C"

        override fun withAlteration(
            alteration: Alteration?,
        ): Note =
            C(alteration)
    }

    data class D(
        override val alteration: Alteration? = null
    ) : Note {
        override val name: String = "D"

        override fun withAlteration(
            alteration: Alteration?,
        ): Note =
            D(alteration)
    }

    data class E(
        override val alteration: Alteration? = null
    ) : Note {
        override val name: String = "E"

        override fun withAlteration(
            alteration: Alteration?,
        ): Note =
            E(alteration)
    }

    data class F(
        override val alteration: Alteration? = null
    ) : Note {
        override val name: String = "F"

        override fun withAlteration(
            alteration: Alteration?,
        ): Note =
            F(alteration)
    }

    data class G(
        override val alteration: Alteration? = null
    ) : Note {
        override val name: String = "G"

        override fun withAlteration(
            alteration: Alteration?,
        ): Note =
            G(alteration)
    }

    data class A(
        override val alteration: Alteration? = null
    ) : Note {
        override val name: String = "A"

        override fun withAlteration(
            alteration: Alteration?,
        ): Note =
            A(alteration)
    }

    data class B(
        override val alteration: Alteration? = null
    ) : Note {
        override val name: String = "B"

        override fun withAlteration(
            alteration: Alteration?,
        ): Note =
            B(alteration)
    }

    companion object {
        val OrderedNotes = listOf(
            C(),
            D(),
            E(),
            F(),
            G(),
            A(),
            B(),
        )
    }

    operator fun plus(other: Interval): Note {
        val initialIndex = OrderedNotes.indexOfFirst { it.name == name }

        var distanceFromFinalNote = when (alteration) {
            null -> 0f
            Alteration.Flat -> 0.5f
            Alteration.Sharp -> -0.5f

        }
        var currentNote = this.withAlteration(null)

        // We count the distance between the starting note + 1 and the final note
        (1 until other.distance).forEach { noteIndex ->
            val nextNoteIndex: Int = (initialIndex + noteIndex) % OrderedNotes.size
            val nextNote = OrderedNotes[nextNoteIndex]

            val notePair = Pair(currentNote, nextNote)
            val distanceBetween = if (notePair in Alteration.DemiAlteration) {
                0.5f
            } else {
                1f
            }
            distanceFromFinalNote += distanceBetween
            currentNote = nextNote
        }

        // We retrieve the final note, without the alteration
        val finalNoteIndex = (initialIndex + other.distance - 1) % OrderedNotes.size
        val finalNote = OrderedNotes[finalNoteIndex]

        // We check for alteration
        return when {
            distanceFromFinalNote > other.value -> finalNote.withAlteration(Alteration.Flat)
            distanceFromFinalNote < other.value -> finalNote.withAlteration(Alteration.Sharp)
            else -> finalNote
        }
    }

    operator fun minus(other: Interval): Note {
        val initialIndex = OrderedNotes.indexOfFirst { it.name == name }

        var distanceFromFinalNote = when (alteration) {
            null -> 0f
            Alteration.Flat -> -0.5f
            Alteration.Sharp -> 0.5f

        }
        var currentNote = this.withAlteration(null)

        // We count the distance between the starting note + 1 and the final note
        (1 until other.distance).forEach { noteIndex ->
            val previousNoteIndex: Int = (initialIndex - noteIndex) safeMod OrderedNotes.size
            val previousNote = OrderedNotes[previousNoteIndex]

            val notePair = Pair(previousNote, currentNote)
            val distanceBetween = if (notePair in Alteration.DemiAlteration) {
                0.5f
            } else {
                1f
            }
            distanceFromFinalNote += distanceBetween
            currentNote = previousNote
        }

        // We retrieve the final note, without the alteration
        val finalNoteIndex = (initialIndex - (other.distance - 1)) safeMod OrderedNotes.size
        val finalNote = OrderedNotes[finalNoteIndex]

        // We check for alteration
        return when {
            distanceFromFinalNote > other.value -> finalNote.withAlteration(Alteration.Sharp)
            distanceFromFinalNote < other.value -> finalNote.withAlteration(Alteration.Flat)
            else -> finalNote
        }
    }

    private infix fun Int.safeMod(size: Int): Int {
        val modResult = this % size

        return if (modResult < 0) {
            size + modResult
        } else {
            modResult
        }
    }
}
