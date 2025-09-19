package studio.lunabee.app.transposer.data

import kotlin.test.Test
import kotlin.test.assertEquals

class NoteTest {
    @Test
    fun givenNote_whenAddingSimpleInterval_thenResultShouldBeCorrect() {
        val initialNote = Note.C()
        val interval = Interval.Third.Major

        val expectedResult = Note.E()

        assertEquals(
            expected = expectedResult,
            actual = initialNote + interval,
        )
    }

    @Test
    fun givenNote_whenAddingIntervalLeadingToSharp_thenResultShouldBeCorrect() {
        val initialNote = Note.A()
        val interval = Interval.Third.Major

        val expectedResult = Note.C(Alteration.Sharp)

        assertEquals(
            expected = expectedResult,
            actual = initialNote + interval,
        )
    }

    @Test
    fun givenNote_whenAddingIntervalLeadingToFlat_thenResultShouldBeCorrect() {
        val initialNote = Note.G()
        val interval = Interval.Third.Minor

        val expectedResult = Note.B(Alteration.Flat)

        assertEquals(
            expected = expectedResult,
            actual = initialNote + interval,
        )
    }

    @Test
    fun givenNote_whenAddingIntervalWithLoop_thenResultShouldBeCorrect() {
        val initialNote = Note.B()
        val interval = Interval.PerfectFifth

        val expectedResult = Note.F(Alteration.Sharp)

        assertEquals(
            expected = expectedResult,
            actual = initialNote + interval,
        )
    }

    @Test
    fun givenNote_whenRemovingInterval_thenResultShouldBeCorrect() {
        val initialNote = Note.A()
        val interval = Interval.Third.Major

        val expectedResult = Note.F()

        assertEquals(
            expected = expectedResult,
            actual = initialNote - interval,
        )
    }

    @Test
    fun givenNote_whenRemovingIntervalLeadingToSharp_thenResultShouldBeCorrect() {
        val initialNote = Note.A()
        val interval = Interval.Second.Minor

        val expectedResult = Note.G(Alteration.Sharp)

        assertEquals(
            expected = expectedResult,
            actual = initialNote - interval,
        )
    }

    @Test
    fun givenNote_whenRemovingIntervalLeadingToFlat_thenResultShouldBeCorrect() {
        val initialNote = Note.C()
        val interval = Interval.Seventh.Major

        val expectedResult = Note.D(Alteration.Flat)

        assertEquals(
            expected = expectedResult,
            actual = initialNote - interval,
        )
    }

    @Test
    fun givenAlteredNote_whenAddingInterval_thenResultShouldBeCorrect() {
        val initialNote = Note.C(Alteration.Sharp)
        val interval = Interval.Third.Minor

        val expectedResult = Note.E()

        assertEquals(
            expected = expectedResult,
            actual = initialNote + interval,
        )
    }

    @Test
    fun givenAlteredNote_whenAddingIntervalLeadingToSharp_thenResultShouldBeCorrect() {
        val initialNote = Note.C(Alteration.Sharp)
        val interval = Interval.PerfectFourth

        val expectedResult = Note.F(Alteration.Sharp)

        assertEquals(
            expected = expectedResult,
            actual = initialNote + interval,
        )
    }

    @Test
    fun givenAlteredNote_whenAddingIntervalLeadingToFlat_thenResultShouldBeCorrect() {
        val initialNote = Note.C(Alteration.Flat)
        val interval = Interval.PerfectFifth

        val expectedResult = Note.G(Alteration.Flat)

        assertEquals(
            expected = expectedResult,
            actual = initialNote + interval,
        )
    }

    @Test
    fun givenAlteredNote_whenRemovingInterval_thenResultShouldBeCorrect() {
        val initialNote = Note.F(Alteration.Sharp)
        val interval = Interval.Third.Major

        val expectedResult = Note.D()

        assertEquals(
            expected = expectedResult,
            actual = initialNote - interval,
        )
    }

    @Test
    fun givenAlteredNote_whenRemovingIntervalLeadingToSharp_thenResultShouldBeCorrect() {
        val initialNote = Note.G(Alteration.Sharp)
        val interval = Interval.PerfectFifth

        val expectedResult = Note.C(Alteration.Sharp)

        assertEquals(
            expected = expectedResult,
            actual = initialNote - interval,
        )
    }

    @Test
    fun givenAlteredNote_whenRemovingIntervalLeadingToFlat_thenResultShouldBeCorrect() {
        val initialNote = Note.A(Alteration.Flat)
        val interval = Interval.PerfectFourth

        val expectedResult = Note.E(Alteration.Flat)

        assertEquals(
            expected = expectedResult,
            actual = initialNote - interval,
        )
    }

    @Test
    fun givenAlteredNote_whenAddingIntervalWithLoop_thenResultShouldBeCorrect() {
        val initialNote = Note.B(Alteration.Flat)
        val interval = Interval.PerfectFourth

        val expectedResult = Note.E(Alteration.Flat)

        assertEquals(
            expected = expectedResult,
            actual = initialNote + interval,
        )
    }
}