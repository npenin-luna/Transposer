package studio.lunabee.app.transposer.app

import android.app.Application
import org.koin.android.ext.koin.androidContext
import studio.lunabee.app.transposer.app.module.ViewModelModule
import studio.lunabee.app.transposer.shared.KoinHelper

class TransposerApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        KoinHelper.init {
            androidContext(this@TransposerApplication)
            modules(ViewModelModule)
        }
    }
}
