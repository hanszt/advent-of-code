plugins {
    id("org.hzt.quizzes.java-conventions")
    kotlin("jvm")
}

description = "Advent of Code 2020"

dependencies {
    implementation(project(":aoc-utils"))
    implementation(libs.hztUtilsGraph)
    implementation("org.jetbrains.kotlin:kotlin-stdlib")
}

kotlin {
    jvmToolchain(25)
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict", "-Xjvm-default=all")
    }
}
