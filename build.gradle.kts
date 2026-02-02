plugins {
    id("java")
    id("org.jetbrains.kotlin.jvm")
}

group = "com.afsdelusions"
version = "1.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25

    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

repositories {
    mavenCentral()
}

tasks.withType<JavaCompile>().configureEach {
    options.encoding = "UTF-8"
}

dependencies {
    compileOnly(files("libs/HytaleServer.jar"))
    implementation("org.jetbrains.kotlin:kotlin-stdlib-jdk8")
}

tasks.jar {
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE

    archiveBaseName.set("RpgSystemsTutorial")
    archiveVersion.set(version.toString())

    from({
        configurations.compileClasspath.map { config -> config.files.map { if (it.isDirectory) it else zipTree(it) } }
    })
}

tasks.register<Copy>("deployToServer") {
    dependsOn(tasks.jar)
    from(tasks.jar.get().archiveFile)
    into(file("../../dev-server/mods"))
}