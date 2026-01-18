plugins {
    id("org.hzt.quizzes.java-conventions")
    kotlin("jvm")
}

description = "advent-of-code-2025"

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":aoc-utils"))
    implementation("org.jetbrains.kotlin:kotlin-stdlib")
}

kotlin {
    jvmToolchain(25)
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict", "-Xjvm-default=all")
    }
}
