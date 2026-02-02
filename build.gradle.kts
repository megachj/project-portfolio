plugins {
    kotlin("jvm") version "2.3.0"
}

group = "sunset"
version = "1.0.0"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

kotlin {
    jvmToolchain(25)
    // Kotlin 2.3.0부터 jvmTarget 25 지정 가능
    compilerOptions {
        jvmTarget.set(org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_25)
    }
}

dependencies {
    implementation(kotlin("stdlib"))
}
