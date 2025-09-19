package studio.lunabee.app.transposer.app.destination.transpose.state

import studio.lunabee.app.transposer.data.Note

data class NoteSelectionState(
    val enharmonic: List<Note>,
    val switched: Boolean,
) {
    val selectedNote: Note = if (switched && enharmonic.size > 1) {
        enharmonic.last()
    } else {
        enharmonic.first()
    }
}