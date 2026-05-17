pluginManagement {
    System.setProperty("compose.skiko.version", "0.148.0")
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
}

rootProject.name = "coil-root"

// https://docs.gradle.org/7.4/userguide/declaring_dependencies.html#sec:type-safe-project-accessors
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

// Public modules
include(
    "coil",
    "coil-core",
    "coil-compose",
    "coil-compose-core",
    "coil-network-core",
    "coil-network-ktor2",
    "coil-network-ktor3",
    "coil-network-okhttp",
    "coil-network-cache-control",
    "coil-gif",
    "coil-lint",
    "coil-svg",
    "coil-video",
    "coil-bom",
    "coil-test",
)

// Private modules
include(
    "internal:benchmark",
    "internal:test-compose-screenshot",
    "internal:test-compose-ui-multiplatform",
    "internal:test-paparazzi",
    "internal:test-roborazzi",
    "internal:test-utils",
    "samples:compose",
    "samples:compose-android",
    "samples:shared",
    "samples:view",
)
