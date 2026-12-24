// Модуль core: обычный Kotlin без Android. Тесты выполняются за секунды. Менять не нужно.
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.kotlin.serialization)
}

// Любая Java от 21 подходит: своя Java есть внутри Android Studio, отдельно ставить ее не нужно
java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

kotlin {
    compilerOptions.jvmTarget = JvmTarget.JVM_17
}

dependencies {
    implementation(libs.coroutines.core)
    implementation(libs.serialization.json)
    testImplementation(libs.coroutines.test)
    testImplementation(libs.junit)
}

// z4 – тесты задания З4, extraTests – повышенная сложность, raneeCore – задания прошлых занятий
mapOf("z4" to "*.core.Z4Test", "extraTests" to "*.core.ExtraTest", "raneeCore" to "*.core.ranee.*").forEach { (task, tests) ->
    tasks.register<Test>(task) {
        group = "Задания"
        description = "Тесты $tests"
        testClassesDirs = sourceSets.test.get().output.classesDirs
        classpath = sourceSets.test.get().runtimeClasspath
        filter { includeTestsMatching(tests) }
    }
}
tasks.test {
    filter { excludeTestsMatching("*.core.ExtraTest") }
}
