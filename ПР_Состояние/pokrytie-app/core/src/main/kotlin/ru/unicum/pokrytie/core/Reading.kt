package ru.unicum.pokrytie.core

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json

// Готовый файл. Менять не нужно.

/**
 * Показания датчиков автомобиля за одну секунду: 14 признаков, которые принимает модель сервиса «Покрытие».
 *
 * @property t секунда поездки
 */
@Serializable
data class Reading(
    val t: Int,
    val speed: Double,                                             // скорость, км/ч
    @SerialName("vib_front") val vibFront: Double,                 // вибрация передней подвески, м/с²
    @SerialName("vib_rear") val vibRear: Double,                   // вибрация задней подвески, м/с²
    @SerialName("vib_hf") val vibHf: Double,                       // высокочастотная вибрация кузова, м/с²
    val slip: Double,                                              // проскальзывание колес, %
    @SerialName("air_temp") val airTemp: Double,                   // температура воздуха, °C
    @SerialName("road_temp") val roadTemp: Double,                 // температура дороги, °C
    val humidity: Double,                                          // влажность воздуха, %
    @SerialName("lidar_intensity") val lidarIntensity: Double,     // отражение лидара, от 0 до 1
    @SerialName("camera_brightness") val cameraBrightness: Double, // яркость кадра, от 0 до 255
    @SerialName("cabin_noise") val cabinNoise: Double,             // шум в салоне, дБ
    val wipers: String,                                            // стеклоочистители: вкл, выкл
    @SerialName("time_of_day") val timeOfDay: String,              // день, сумерки, ночь
    val tires: String,                                             // шины: летние, зимние
)

/** Поездка из файла readings.json: 290 строк на 300 секунд. */
val demoReadings: List<Reading> by lazy {
    val file = Reading::class.java.getResourceAsStream("/readings.json") ?: error("Нет файла readings.json")
    Json.decodeFromString(file.bufferedReader(Charsets.UTF_8).use { it.readText() })
}
