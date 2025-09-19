enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

pluginManagement {
    val artifactoryUsername: String = providers.gradleProperty("artifactory_consumer_username")
        .getOrElse("library-consumer-public")
    val artifactoryPassword: String = providers.gradleProperty("artifactory_consumer_api_key")
        .getOrElse("AKCp8k8PbuxYXoLgvNpc5Aro1ytENk3rSyXCwQ71BA4byg3h7iuMyQ6Sd4ZmJtSJcr7XjwMej")

    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
        maven("https://artifactory.lunabee.studio/artifactory/lunabee-gradle-plugin/") {
            credentials {
                username = artifactoryUsername
                password = artifactoryPassword
            }
            mavenContent {
                releasesOnly()
            }
        }
    }
}

dependencyResolutionManagement {
    val artifactoryUsername: String = providers.gradleProperty("artifactory_consumer_username")
        .getOrElse("library-consumer-public")
    val artifactoryPassword: String = providers.gradleProperty("artifactory_consumer_api_key")
        .getOrElse("AKCp8k8PbuxYXoLgvNpc5Aro1ytENk3rSyXCwQ71BA4byg3h7iuMyQ6Sd4ZmJtSJcr7XjwMej")

    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
        mavenLocal()
        maven("https://artifactory.lunabee.studio/artifactory/libs-release-local") {
            credentials {
                username = artifactoryUsername
                password = artifactoryPassword
            }
            mavenContent {
                releasesOnly()
            }
        }
        maven(url = "https://central.sonatype.com/repository/maven-snapshots/") {
            mavenContent {
                snapshotsOnly()
            }
        }
    }
}

plugins {
    id("studio.lunabee.plugins.cache") version "1.0.0"
}

rootProject.name = "Transposer"

include(":app")
include(":core-res")
include(":core-ui")
include(":remote")
include(":remote-ktor")
include(":local")
include(":local-room")
include(":shared")
include(":domain")
include(":data")
include(":repository")
include(":error")

project(":app").projectDir = File("Transposer_Android/app")
project(":core-res").projectDir = File("Transposer_Android/core-res")
project(":core-ui").projectDir = File("Transposer_Android/core-ui")
project(":remote").projectDir = File("Transposer_KMP/remote")
project(":remote-ktor").projectDir = File("Transposer_KMP/remote-ktor")
project(":local").projectDir = File("Transposer_KMP/local")
project(":local-room").projectDir = File("Transposer_KMP/local-room")
project(":domain").projectDir = File("Transposer_KMP/domain")
project(":data").projectDir = File("Transposer_KMP/data")
project(":repository").projectDir = File("Transposer_KMP/repository")
project(":error").projectDir = File("Transposer_KMP/error")
project(":shared").projectDir = File("Transposer_KMP/shared")
