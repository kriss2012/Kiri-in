plugins {
    id("com.android.application") version "8.2.2" apply false
    id("com.android.library") version "8.2.2" apply false
    id("org.jetbrains.kotlin.android") version "1.9.22" apply false
    id("org.jetbrains.kotlin.plugin.serialization") version "1.9.22" apply false
    id("com.google.dagger.hilt.android") version "2.50" apply false
    id("com.google.gms.google-services") version "4.4.0" apply false
}

subprojects {
    tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile>().configureEach {
        kotlinOptions {
            jvmTarget = "17"
            freeCompilerArgs += "-opt-in=kotlinx.serialization.ExperimentalSerializationApi"
        }
    }

    configurations.all {
        resolutionStrategy {
            force("androidx.compose.runtime:runtime:1.5.4")
            force("androidx.compose.ui:ui-geometry:1.5.4")
            force("androidx.compose.ui:ui-unit:1.5.4")
            force("androidx.compose.foundation:foundation-layout:1.5.4")
        }
    }
}
