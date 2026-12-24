package ru.unicum.pokrytie.core

// Готовый файл. Менять не нужно.

/**
 * Двенадцать поездок двух автомобилей для примеров и тестов.
 *
 * Покрытие здесь записано кодом, как его присылает сервер, и превращается в Surface
 * функцией surfaceFromCode.
 */
val demoTrips: List<Trip> by lazy {
    listOf(
        trip(1, 1, "2027-04-01", 42.0, "dry", "Кемерово – Ленинск-Кузнецкий"),
        trip(2, 1, "2027-04-02", 12.5, "wet", "дождь после обеда"),
        trip(3, 2, "2027-04-02", 8.4, "dirt", "подъезд к полигону"),
        trip(4, 1, "2027-04-03", 110.0, "dry", "Кемерово – Новокузнецк, половина пути"),
        trip(5, 2, "2027-04-05", 6.3, "snow", "снег ночью, полигон"),
        trip(6, 2, "2027-04-05", 9.1, "dirt"),
        trip(7, 1, "2027-04-06", 31.2, "wet", "мокрая трасса"),
        trip(8, 1, "2027-04-07", 18.6, "dry"),
        trip(9, 2, "2027-04-08", 4.9, "snow", "гололед у ворот"),
        trip(10, 1, "2027-04-09", 27.7, "wet", "туман"),
        trip(11, 2, "2027-04-10", 10.0, "dirt"),
        trip(12, 1, "2027-04-12", 55.3, "dry"),
    )
}

private fun trip(id: Int, carId: Int, date: String, distance: Double, code: String, note: String = ""): Trip {
    val surface = surfaceFromCode(code) ?: error("Нет покрытия с кодом $code")
    return Trip(id, carId, date, distance, surface, note)
}
