// Примеры из теории: gradlew primer -Pn=1. Менять не нужно.
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.jvm)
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
    implementation(project(":core"))
    implementation(libs.coroutines.core)
}

tasks.register<JavaExec>("primer") {
    group = "Задания"
    description = "Запустить пример из теории: gradlew primer -Pn=1"
    val number = providers.gradleProperty("n").orElse("1").get().padStart(2, '0')
    val file = fileTree("src/main/kotlin/primery").files.map { it.nameWithoutExtension }.find { it.startsWith("P$number") }
    classpath = sourceSets.main.get().runtimeClasspath
    jvmArgs("-Dstdout.encoding=UTF-8")
    mainClass = "primery.${file ?: "P$number"}Kt"
}
