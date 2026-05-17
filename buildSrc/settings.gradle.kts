rootProject.name = "coil"

pluginManagement {
    repositories {
        mavenLocal()
        google()
        mavenCentral()
        gradlePluginPortal()
//        maven { url = uri("https://maven.pkg.jetbrains.space") }
        maven { url = uri("https://services.gradle.org/distributions-snapshots") }
        maven { url = uri("https://androidx.dev/studio/builds/15207083/artifacts/artifacts/repository") }
        maven { url = uri("https://packages.jetbrains.team/maven/p/kt/dev") }
        maven { url = uri("https://maven.pkg.jetbrains.space/kotlin/p/kotlin/dev") }
        maven { url = uri("https://oss.sonatype.org/content/repositories/snapshots") }
        // Add this for JetBrains Compose dev/alpha builds
        maven { url = uri("https://maven.pkg.jetbrains.space/public/p/compose/dev") }
    }
}

dependencyResolutionManagement {
    repositories {
        mavenLocal()
        google()
        mavenCentral()
        gradlePluginPortal()
//        maven { url = uri("https://maven.pkg.jetbrains.space") }
        maven { url = uri("https://services.gradle.org/distributions-snapshots") }
        maven { url = uri("https://androidx.dev/studio/builds/15207083/artifacts/artifacts/repository") }
        maven { url = uri("https://packages.jetbrains.team/maven/p/kt/dev") }
        maven { url = uri("https://maven.pkg.jetbrains.space/kotlin/p/kotlin/dev") }
        maven { url = uri("https://oss.sonatype.org/content/repositories/snapshots") }
        // Add this for JetBrains Compose dev/alpha builds
        maven { url = uri("https://maven.pkg.jetbrains.space/public/p/compose/dev") }
    }
    versionCatalogs {
        create("libs") {
            from(files("../gradle/libs.versions.toml"))
        }
    }
}
