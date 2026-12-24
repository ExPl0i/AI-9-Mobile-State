// Состав проекта и места, откуда Gradle берет библиотеки. Менять не нужно.
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "pokrytie-app"
include(":core")       // правила и расчеты на чистом Kotlin
include(":app")        // экраны приложения для Android
include(":examples")   // примеры из теории
