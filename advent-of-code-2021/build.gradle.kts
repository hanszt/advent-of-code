plugins {
    id("org.hzt.quizzes.java-conventions")
    kotlin("jvm")
}

description = "Advent of Code 2021"

dependencies {
    implementation(project(":aoc-utils"))
    implementation(libs.hztUtilsGraph)
}

kotlin {
    jvmToolchain(25)
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict", "-Xjvm-default=all", "-Xwhen-guards")
    }
}
