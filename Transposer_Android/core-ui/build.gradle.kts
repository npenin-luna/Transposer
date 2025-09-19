plugins {
    `android-library-convention`
}

lbAndroidLibrary {
    android {
        namespace = "studio.lunabee.app.transposer.coreui"
        withCompose = true
    }
}

dependencies {
    implementation(platform(libs.androidxComposeBom))

    implementation(libs.androidxComposeFoundation)
    implementation(libs.androidxComposeMaterial3)
    implementation(libs.androidxComposeUi)

    api(projects.coreRes)
}
