rootProject.name = "ShopifyModularMonolith"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")

// Core Modules
include(":app")
include(":core:common")
include(":core:designsystem")
include(":core:network")
include(":core:database")

// Feature Modules
include(":feature:auth")
include(":feature:catalog")
include(":feature:cart")
include(":feature:orders")
include(":feature:profile")
include(":feature:splash")
include(":feature:search")
include(":feature:wishlist")
include(":feature:notifications")

pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "0.10.0"
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}
