plugins {
    kotlin("jvm")
    `java-gradle-plugin`
    id("com.vanniktech.maven.publish")
}


dependencies {
    implementation(project(":figlekt-generator"))
    implementation(gradleApi())
    implementation("org.jetbrains.kotlin:kotlin-gradle-plugin:2.4.20")
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_17)
    }
}

gradlePlugin {
    plugins {
        create("figlektFonts") {
            id = "io.github.godox.figlekt.fonts"
            displayName = "Figlekt fonts"
            description = "Generates FigletFont classes and Font extensions from the .flf files of each source set."
            implementationClass = "io.github.godox.figlekt.fonts.FiglektFontsPlugin"
        }
    }
}

mavenPublishing {
    publishToMavenCentral()
    if (providers.gradleProperty("signingInMemoryKey").isPresent) {
        signAllPublications()
    }

    coordinates(group.toString(), "figlekt-plugin", version.toString())

    pom {
        name.set("figlekt-plugin")
        description.set("Gradle plugin that generates Figlekt Font classes from .flf files.")
        inceptionYear.set("2026")
        url.set("https://github.com/Godox/figlekt/")
        licenses {
            license {
                name.set("MIT License")
                url.set("https://opensource.org/licenses/MIT")
                distribution.set("repo")
            }
        }
        developers {
            developer {
                id.set("Godox")
                name.set("Godox")
                url.set("https://github.com/Godox/")
            }
        }
        scm {
            url.set("https://github.com/Godox/figlekt/")
            connection.set("scm:git:git://github.com/Godox/figlekt.git")
            developerConnection.set("scm:git:ssh://git@github.com/Godox/figlekt.git")
        }
    }
}