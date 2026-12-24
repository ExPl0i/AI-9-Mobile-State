// Общая настройка сборки. Менять не нужно.
import org.gradle.api.tasks.testing.logging.TestExceptionFormat
import org.gradle.api.tasks.testing.logging.TestLogEvent

plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.jvm) apply false
    alias(libs.plugins.kotlin.compose) apply false
    alias(libs.plugins.kotlin.serialization) apply false
}

// Как печатать результат тестов: каждый тест отдельной строкой, в конце итог задания
subprojects {
    tasks.withType<Test>().configureEach {
        outputs.upToDateWhen { false }   // тесты запускаются каждый раз, даже если код не менялся
        testLogging {
            events = setOf(TestLogEvent.PASSED, TestLogEvent.FAILED, TestLogEvent.SKIPPED)
            exceptionFormat = TestExceptionFormat.FULL
            showStackTraces = false   // только причина, без списка вызовов
            showCauses = true
        }
        val taskName = name
        afterSuite(KotlinClosure2<TestDescriptor, TestResult, Unit>({ suite, result ->
            if (suite.parent == null) {
                println("\n$taskName: зеленых тестов ${result.successfulTestCount} из ${result.testCount}\n")
            }
        }))
    }
}

// Какой модуль проверяет какое задание
val zadaniya = mapOf("z1" to ":app", "z2" to ":app", "z3" to ":app", "z4" to ":core", "z5" to ":app", "z6" to ":app")

tasks.register("zadaniya") {
    group = "Задания"
    description = "Проверить задания З1–З6"
    dependsOn(zadaniya.map { (name, module) -> "$module:$name" })
}
tasks.register("extra") {
    group = "Задания"
    description = "Проверить задания повышенной сложности"
    dependsOn(":core:extraTests")
}
tasks.register("ranee") {
    group = "Задания"
    description = "Проверить, что задания прошлых занятий по-прежнему работают"
    dependsOn(":core:raneeCore", ":app:raneeApp")
}
