package studio.lunabee.app.transposer.app.destination.transpose

enum class TranspositionMode(val value: String) {
    Note("Note"),
    Scale("Scale"),
    Chord("Chord");

    companion object {
        fun fromString(value: String): TranspositionMode =
            entries.firstOrNull { it.value == value } ?: Note
    }
}