@file:OptIn(org.jetbrains.kotlin.gradle.ExperimentalWasmDsl::class)

plugins {
    kotlin("multiplatform")
}


kotlin {
    wasmJs {
        browser {
            commonWebpackConfig {
                outputFileName = "figlekt.js"
            }
        }
        binaries.executable()
    }

    sourceSets {
        named("wasmJsMain") {
            dependencies {
                implementation(project(":figlekt-generator"))
                implementation(project(":figlekt-core"))
                implementation("org.jetbrains.kotlinx:kotlinx-browser:0.5.0")
            }
        }
    }
}

tasks.register("bundleFigletFonts") {
    group = "distribution"
    description = "Downloads FIGlet .flf fonts into the webapp distribution for static hosting."
    dependsOn("wasmJsBrowserDistribution")

    val distDir = layout.buildDirectory.dir("dist/wasmJs/productionExecutable/figlet")
    outputs.dir(distDir)

    doLast {
        val dir = distDir.get().asFile
        dir.mkdirs()
        val base = uri("https://www.figlet.org/fonts/").toURL()
        val html = base.readText()
        val names = Regex("""href="([A-Za-z0-9._-]+\.flf)"""")
            .findAll(html)
            .map { it.groupValues[1] }
            .toSortedSet()
        names.forEach { name ->
            val data = uri("https://www.figlet.org/fonts/$name").toURL().readBytes()
            if (data.size >= 5 && data.copyOfRange(0, 5).contentEquals("flf2a".toByteArray())) {
                dir.resolve(name).writeBytes(data)
            }
        }
        println("Bundled ${names.size} FIGlet fonts into ${dir.path}")
    }
}