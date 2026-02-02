/**
 * Kotlin Gradle 설정 공식 문서
 * https://kotlinlang.org/docs/gradle.html
 */

rootProject.name = "project-portfolio"

pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }

    /**
     * 플러그인 버전 중앙 관리
     * - Gradle 9.3.1
     * - Kotlin 2.3.0 (JVM 25 지원)
     * - SpringBoot 4.2.0
     */
    val versions = mapOf(
        // Kotlin
        "kotlin" to "2.3.0",

        // Spring
        "springBoot" to "4.2.0",
        "springDependencyManagement" to "1.1.7",

        // Build / Tooling
        "ktlint" to "14.0.1",
        "jib" to "3.4.3",
        "node" to "7.1.0",
        "foojay" to "0.8.0"
    )

    resolutionStrategy {
        eachPlugin {
            when {
                // Kotlin 계열 플러그인 (namespace 기반)
                requested.id.namespace == "org.jetbrains.kotlin" ->
                    useVersion(versions.getValue("kotlin"))

                requested.id.id == "org.springframework.boot" ->
                    useVersion(versions.getValue("springBoot"))

                requested.id.id == "io.spring.dependency-management" ->
                    useVersion(versions.getValue("springDependencyManagement"))

                requested.id.id == "org.jlleitschuh.gradle.ktlint" ->
                    useVersion(versions.getValue("ktlint"))

                requested.id.id == "com.google.cloud.tools.jib" ->
                    useVersion(versions.getValue("jib"))

                requested.id.id == "com.github.node-gradle.node" ->
                    useVersion(versions.getValue("node"))

                requested.id.id == "org.gradle.toolchains.foojay-resolver-convention" ->
                    useVersion(versions.getValue("foojay"))
            }
        }
    }
}

/**
 * Foojay Toolchains Resolver
 *
 * - JVM Toolchain 자동 다운로드
 * - 멀티 JDK 환경에서 유용
 * - Gradle 9.x + JDK 21/25 조합에서 안정적
 *
 * 필요할 때만 apply 하도록 apply false 유지
 *
 * https://plugins.gradle.org/plugin/org.gradle.toolchains.foojay-resolver-convention
 * https://github.com/gradle/foojay-toolchains
 */
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") apply false
}
