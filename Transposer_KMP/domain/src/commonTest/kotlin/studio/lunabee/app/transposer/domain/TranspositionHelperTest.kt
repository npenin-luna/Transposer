package studio.lunabee.app.transposer.domain

import studio.lunabee.app.transposer.data.Alteration
import studio.lunabee.app.transposer.data.Interval
import studio.lunabee.app.transposer.data.Mode
import studio.lunabee.app.transposer.data.Note
import kotlin.test.Test
import kotlin.test.assertEquals

class TranspositionHelperTest {
    @Test
    fun givenChord_whenTransposingDown_thenShouldBeCorrect() {
        val initialChord = listOf(
            Note.C(),
            Note.E(),
            Note.G(),
        )
        val interval = Interval.Third.Minor

        val expectedResult = listOf(
            Note.A(),
            Note.C(Alteration.Sharp),
            Note.E()
        )

        assertEquals(
            expected = expectedResult,
            actual = TranspositionHelper.transpose(
                notes = initialChord,
                interval = interval,
                direction = TranspositionHelper.TranspositionDirection.Down
            )
        )
    }

    @Test
    fun givenChord_whenTransposingUp_thenShouldBeCorrect() {
        val initialChord = listOf(
            Note.G(),
            Note.B(Alteration.Flat),
            Note.D(),
        )
        val interval = Interval.Third.Major

        val expectedResult = listOf(
            Note.B(),
            Note.D(),
            Note.F(Alteration.Sharp)
        )

        assertEquals(
            expected = expectedResult,
            actual = TranspositionHelper.transpose(
                notes = initialChord,
                interval = interval,
                direction = TranspositionHelper.TranspositionDirection.Up
            )
        )
    }

    @Test
    fun givenScale_whenTransposingDown_thenShouldBeCorrect() {
        val initialScale = ScaleHelper.buildScale(
            initialNote = Note.E(Alteration.Flat),
            mode = Mode.Ionian,
        )
        val expectedScale = ScaleHelper.buildScale(
            initialNote = Note.C(),
            mode = Mode.Ionian,
        )

        assertEquals(
            expected = expectedScale,
            actual = TranspositionHelper.transposeScale(
                scale = initialScale,
                interval = Interval.Third.Minor,
                direction = TranspositionHelper.TranspositionDirection.Down,
            )
        )
    }
}