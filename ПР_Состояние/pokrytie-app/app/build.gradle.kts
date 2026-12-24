// Модуль app: приложение для Android. Менять не нужно.
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

android {
    namespace = "ru.unicum.pokrytie"
    compileSdk {
        version = release(37) { minorApiLevel = 2 }   // этого выпуска требует Compose
    }
    defaultConfig {
        applicationId = "ru.unicum.pokrytie"
        minSdk = 26        // Android 8.0 и новее
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"
    }
    buildFeatures {
        compose = true
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    testOptions {
        unitTests.isIncludeAndroidResources = true
    }
}

kotlin {
    compilerOptions.jvmTarget = JvmTarget.JVM_17
}

// Android для тестов экрана: Robolectric запускает его прямо на компьютере, телефон не нужен.
// Файл скачивает Gradle вместе с остальными библиотеками, поэтому тесты работают и без интернета.
val robolectricAndroid: Configuration by configurations.creating

dependencies {
    implementation(project(":core"))
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.material3)
    implementation(libs.compose.tooling.preview)
    implementation(libs.activity.compose)
    implementation(libs.lifecycle.viewmodel.compose)
    implementation(libs.lifecycle.runtime.compose)
    implementation(libs.coroutines.core)
    debugImplementation(libs.compose.tooling)
    debugImplementation(libs.compose.test.manifest)

    testImplementation(platform(libs.compose.bom))
    testImplementation(libs.compose.test.junit4)
    testImplementation(libs.junit)
    testImplementation(libs.coroutines.test)
    testImplementation(libs.robolectric)
    robolectricAndroid(libs.robolectric.android)
}

tasks.withType<Test>().configureEach {
    val androidJar = robolectricAndroid
    doFirst {
        systemProperty("robolectric.offline", "true")
        systemProperty("robolectric.dependency.dir", androidJar.singleFile.parent)
        systemProperty("snapshots.dir", layout.buildDirectory.dir("snapshots").get().asFile.path)
    }
    maxHeapSize = "1536m"
}

// z1, z2, z3, z5, z6 – тесты заданий, raneeApp – задания прошлых занятий, snapshot – снимки экрана в app/build/snapshots
val testTasks = listOf("z1", "z2", "z3", "z5", "z6").associateWith { "*.pokrytie.${it.uppercase()}Test" } +
    mapOf("raneeApp" to "*.pokrytie.ranee.*", "snapshot" to "*.pokrytie.Snapshot")

afterEvaluate {
    val base = tasks.named<Test>("testDebugUnitTest")
    testTasks.forEach { (task, tests) ->
        tasks.register<Test>(task) {
            group = "Задания"
            description = if (task == "snapshot") "Снимки экрана без телефона" else "Тесты $tests"
            testClassesDirs = base.get().testClassesDirs
            classpath = base.get().classpath
            dependsOn(base.get().taskDependencies)
            filter { includeTestsMatching(tests) }
        }
    }
}
