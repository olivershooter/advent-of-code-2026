plugins {
    kotlin("jvm") version "2.2.21" // shortcut: the VS Code Kotlin extension (compiler 2.1) cannot read newer stdlib metadata; bump when it upgrades
    application
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

application {
    mainClass = "aoc.AppKt"
}

tasks.test {
    useJUnitPlatform()
}
