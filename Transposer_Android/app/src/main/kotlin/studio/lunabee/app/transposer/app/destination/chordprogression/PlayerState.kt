package studio.lunabee.app.transposer.app.destination.chordprogression

import kotlin.time.Duration

data class PlayerState(
    val isPlaying: Boolean,
    val currentPos: Int,
    val tempo: Duration,
    val bars: Int,
)
