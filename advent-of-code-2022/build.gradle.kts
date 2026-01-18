plugins {
    id("org.hzt.quizzes.java-conventions")
    kotlin("jvm")
}

description = "Advent of Code 2022"

dependencies {
    implementation(project(":aoc-utils"))
    implementation(libs.hztUtilsGraph)
}

kotlin {
    jvmToolchain(25)
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict", "-Xjvm-default=all")
    }
}
