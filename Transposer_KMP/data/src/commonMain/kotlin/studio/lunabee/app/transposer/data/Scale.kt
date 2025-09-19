package studio.lunabee.app.transposer.data

data class Scale(
    val mode: Mode,
    val notes: List<Note>
) {
    fun transform(transformation: ScaleTransformation): Scale =
        copy(
            notes = transformation.transform(tonic = notes.first()),
        )
}