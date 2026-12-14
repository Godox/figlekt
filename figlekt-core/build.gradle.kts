import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    kotlin("multiplatform")
    id("com.vanniktech.maven.publish")
}


kotlin {
    jvm {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }
    }

    js {
        nodejs()
    }

    wasmJs {
        nodejs()
    }

    iosX64()
    iosArm64()
    iosSimulatorArm64()

    sourceSets {
        commonTest {
            dependencies {
                implementation(kotlin("test"))
            }
        }
        jvmTest {
            dependencies {
                implementation("org.junit.jupiter:junit-jupiter-api:5.10.1")
                runtimeOnly("org.junit.jupiter:junit-jupiter-engine:5.10.1")
            }
        }
    }
}

mavenPublishing {
    publishToMavenCentral()
    if (providers.gradleProperty("signingInMemoryKey").isPresent) {
        signAllPublications()
    }

    coordinates(group.toString(), "figlekt-core", version.toString())

    pom {
        name.set("figlekt-core")
        description.set("A FIGlet utility for Kotlin Multiplatform, with embedded fonts compiled into common code.")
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

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
}

val macHost = System.getProperty("os.name").orEmpty().startsWith("Mac", ignoreCase = true)
if (!macHost) {
    tasks.matching { task ->
        task.name.contains("ios", ignoreCase = true) && task.name.contains("test", ignoreCase = true)
    }.configureEach {
        enabled = false
    }
}