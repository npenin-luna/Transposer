package studio.lunabee.app.transposer.data

sealed interface Alteration {
    val name: String
    val value: Float

    data object Flat : Alteration {
        override val name: String = "b"
        override val value: Float = -0.5f
    }

    data object Sharp : Alteration {
        override val name: String = "#"
        override val value: Float = 0.5f
    }

    companion object {
        // List of demi alteration
        val DemiAlteration: List<Pair<Note, Note>> = listOf(
            Pair(Note.E(), Note.F()),
            Pair(Note.B(), Note.C()),
        )
    }
}