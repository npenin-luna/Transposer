plugins {
    `kmp-library-jvm-convention`
}

kotlin {
    sourceSets {
        commonTest.dependencies {
            implementation(libs.kotlinTest)
        }
    }
}