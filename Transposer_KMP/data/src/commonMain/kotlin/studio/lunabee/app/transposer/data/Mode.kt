package studio.lunabee.app.transposer.data

sealed interface Mode {
    val steps: List<Float>

    data object Ionian : Mode {
        override val steps: List<Float> = listOf(
            1f,
            1f,
            0.5f,
            1f,
            1f,
            1f,
            0.5f,
        )
    }

    data object Dorian : Mode {
        override val steps: List<Float> = listOf(
            1f,
            0.5f,
            1f,
            1f,
            1f,
            0.5f,
            1f,
        )
    }

    data object Phrygian : Mode {
        override val steps: List<Float> = listOf(
            0.5f,
            1f,
            1f,
            1f,
            0.5f,
            1f,
            1f,
        )
    }

    data object Lydian : Mode {
        override val steps: List<Float> = listOf(
            1f,
            1f,
            1f,
            0.5f,
            1f,
            1f,
            0.5f,
        )
    }

    data object Mixolydian : Mode {
        override val steps: List<Float> = listOf(
            1f,
            1f,
            0.5f,
            1f,
            1f,
            0.5f,
            1f,
        )
    }

    data object Aeolian : Mode {
        override val steps: List<Float> = listOf(
            1f,
            0.5f,
            1f,
            1f,
            0.5f,
            1f,
            1f,
        )
    }

    data object Locrian : Mode {
        override val steps: List<Float> = listOf(
            0.5f,
            1f,
            1f,
            0.5f,
            1f,
            1f,
            1f,
        )
    }

    companion object {
        val Major = Ionian
        val Minor = Aeolian

        val OrderedModes: List<Mode> = listOf(
            Ionian,
            Dorian,
            Phrygian,
            Lydian,
            Mixolydian,
            Aeolian,
            Locrian,
        )
    }
}