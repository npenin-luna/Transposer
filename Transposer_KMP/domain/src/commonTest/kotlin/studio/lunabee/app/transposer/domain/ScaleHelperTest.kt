package studio.lunabee.app.transposer.domain

import studio.lunabee.app.transposer.data.Alteration
import studio.lunabee.app.transposer.data.Mode
import studio.lunabee.app.transposer.data.Note
import studio.lunabee.app.transposer.data.Scale
import kotlin.test.Test
import kotlin.test.assertEquals

class ScaleHelperTest {
    @Test
    fun givenInitialNote_whenConvertingToScale_thenShouldBeCorrect() {
        val initialNote = Note.G()
        val expectedScale = Scale(
            notes = listOf(
                Note.G(),
                Note.A(),
                Note.B(),
                Note.C(),
                Note.D(),
                Note.E(),
                Note.F(Alteration.Sharp),
                Note.G()
            ),
            mode = Mode.Ionian
        )

        assertEquals(
            expected = expectedScale,
            actual = ScaleHelper.buildScale(
                initialNote = initialNote,
                mode = Mode.Ionian,
            )
        )
    }
}