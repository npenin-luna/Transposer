package studio.lunabee.app.transposer.data

import kotlin.math.exp
import kotlin.test.Test
import kotlin.test.assertEquals

class ChordTest {
    @Test
    fun givenInitialChord_whenBuildingMajorChord_thenShouldBeCorrect() {
        val expectedChordNotes = listOf(
            Note.G(),
            Note.B(),
            Note.D(),
            Note.F(Alteration.Sharp),
        )
        val chord = Chord(
            initialNote = Note.G(),
            denomination = Chord.Denomination.Major,
            modifiers = listOf(
                Chord.Modifier.MajorSeventh,
            )
        )

        assertEquals(
            expected = expectedChordNotes,
            actual = chord.notes,
        )
    }

    @Test
    fun givenInitialChord_whenBuildingMinorChord_thenShouldBeCorrect() {
        val expectedChordNotes = listOf(
            Note.G(),
            Note.B(Alteration.Flat),
            Note.D(),
        )
        val chord = Chord(
            initialNote = Note.G(),
            denomination = Chord.Denomination.Minor,
            modifiers = emptyList(),
        )

        assertEquals(
            expected = expectedChordNotes,
            actual = chord.notes,
        )
    }

    @Test
    fun givenInitialChord_whenBuildingAugmentedChord_thenShouldBeCorrect() {
        val expectedChordNotes = listOf(
            Note.B(),
            Note.D(Alteration.Sharp),
            Note.G(),
        )
        val chord = Chord(
            initialNote = Note.B(),
            denomination = Chord.Denomination.Augmented,
            modifiers = emptyList(),
        )

        assertEquals(
            expected = expectedChordNotes,
            actual = chord.notes,
        )
    }

    @Test
    fun givenInitialChord_whenBuildingDiminishedChord_thenShouldBeCorrect() {
        val expectedChordNotes = listOf(
            Note.E(Alteration.Flat),
            Note.G(Alteration.Flat),
            Note.A(),
        )
        val chord = Chord(
            initialNote = Note.E(Alteration.Flat),
            denomination = Chord.Denomination.Diminished,
            modifiers = emptyList(),
        )

        assertEquals(
            expected = expectedChordNotes,
            actual = chord.notes,
        )
    }

    @Test
    fun givenNotes_whenFindingCorrespondingChord_thenShouldBeMajor() {
        val notes = listOf(
            Note.C(),
            Note.E(),
            Note.G(),
            Note.B(),
        )
        val expectedChord = Chord(
            initialNote = Note.C(),
            denomination = Chord.Denomination.Major,
            modifiers = listOf(
                Chord.Modifier.MajorSeventh
            )
        )

        assertEquals(
            expected = expectedChord,
            actual = Chord.fromNotes(notes = notes)
        )
    }

    @Test
    fun givenNotes_whenFindingCorrespondingChord_thenShouldBeMinor() {
        val notes = listOf(
            Note.D(),
            Note.F(),
            Note.A(),
            Note.C(),
        )
        val expectedChord = Chord(
            initialNote = Note.D(),
            denomination = Chord.Denomination.Minor,
            modifiers = listOf(
                Chord.Modifier.MinorSeventh
            )
        )

        assertEquals(
            expected = expectedChord,
            actual = Chord.fromNotes(notes = notes)
        )
    }

    @Test
    fun givenNotes_whenFindingCorrespondingChord_thenShouldBeDominant() {
        val notes = listOf(
            Note.G(),
            Note.B(),
            Note.D(),
            Note.F(),
        )
        val expectedChord = Chord(
            initialNote = Note.G(),
            denomination = Chord.Denomination.Major,
            modifiers = listOf(
                Chord.Modifier.MinorSeventh
            )
        )

        assertEquals(
            expected = expectedChord,
            actual = Chord.fromNotes(notes = notes)
        )
    }

    @Test
    fun givenNotes_whenFindingCorrespondingChord_thenShouldBeDiminished() {
        val notes = listOf(
            Note.B(),
            Note.D(),
            Note.F(),
            Note.A(),
        )
        val expectedChord = Chord(
            initialNote = Note.B(),
            denomination = Chord.Denomination.Diminished,
            modifiers = listOf(
                Chord.Modifier.MinorSeventh
            )
        )

        assertEquals(
            expected = expectedChord,
            actual = Chord.fromNotes(notes = notes)
        )
    }
}