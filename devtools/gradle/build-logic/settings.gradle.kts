pluginManagement {
    repositories {
        // Prefer the same Maven Central mirror used by Quarkus CI to avoid Central rate limits.
        maven {
            name = "googleMavenCentral"
            url = uri("https://maven-central.storage-download.googleapis.com/maven2/")
        }
        gradlePluginPortal()
        mavenCentral()
    }
}

@Suppress("UnstableApiUsage")
dependencyResolutionManagement {
    repositories {
        // Prefer the same Maven Central mirror used by Quarkus CI to avoid Central rate limits.
        maven {
            name = "googleMavenCentral"
            url = uri("https://maven-central.storage-download.googleapis.com/maven2/")
        }
        mavenCentral()
        gradlePluginPortal()
    }

    versionCatalogs {
        create("libs") {
            from(files("../gradle/libs.versions.toml"))
        }
    }
}
