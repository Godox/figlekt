plugins {
    kotlin("multiplatform")
    id("com.vanniktech.maven.publish")
}


kotlin {
    jvm()

    wasmJs {
        nodejs()
    }

    sourceSets {
        commonTest {
            dependencies {
                implementation(kotlin("test"))
            }
        }
    }
}

mavenPublishing {
    publishToMavenCentral()
    if (providers.gradleProperty("signingInMemoryKey").isPresent) {
        signAllPublications()
    }

    coordinates(group.toString(), "figlekt-generator", version.toString())

    pom {
        name.set("figlekt-generator")
        description.set("Generates Kotlin source for Figlekt fonts from FIGlet .flf files.")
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
