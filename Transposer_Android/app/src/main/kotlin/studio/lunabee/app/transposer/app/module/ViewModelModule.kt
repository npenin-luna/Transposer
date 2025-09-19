package studio.lunabee.app.transposer.app.module

import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import studio.lunabee.app.transposer.app.destination.chordprogression.ChordProgressionViewModel
import studio.lunabee.app.transposer.app.destination.transpose.TranspositionViewModel

val ViewModelModule = module {
    viewModelOf(::TranspositionViewModel)
    viewModelOf(::ChordProgressionViewModel)
}