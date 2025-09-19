plugins {
    alias(libs.plugins.kotlinxSerialization)
    alias(libs.plugins.lbAndroidApplication)
    alias(libs.plugins.lbAndroidFlavors)
}

android {
    namespace = "studio.lunabee.app.transposer.app"
    defaultConfig {
        versionCode = ProjectConfig.Android.envVersionCode
        versionName = ProjectConfig.Android.envVersionName
    }

    compileOptions {
        isCoreLibraryDesugaringEnabled = true
    }
}

dependencies {
    coreLibraryDesugaring(libs.desugarJdkLibs)

    implementation(platform(libs.androidxComposeBom))
    implementation(platform(libs.lbBom))

    implementation(libs.androidxActivityCompose)
    implementation(libs.androidxAppcompat)
    implementation(libs.androidxComposeFoundation)
    implementation(libs.androidxComposeMaterial3)
    implementation(libs.androidxComposeUi)
    implementation(libs.androidxNavigationCompose)
    implementation(libs.kotlinxSerializationJson)
    implementation(libs.lbCore)
    implementation(libs.lbcPresenter)

    implementation(libs.materialIconsExtended)

    implementation(projects.coreUi)
    implementation(projects.domain)
    implementation(projects.shared)
}
