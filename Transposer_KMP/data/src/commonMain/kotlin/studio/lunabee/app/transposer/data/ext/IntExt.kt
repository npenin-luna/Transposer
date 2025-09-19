package studio.lunabee.app.transposer.data.ext

infix fun Int.safeMod(size: Int): Int {
    val modResult = this % size

    return if (modResult < 0) {
        size + modResult
    } else {
        modResult
    }
}