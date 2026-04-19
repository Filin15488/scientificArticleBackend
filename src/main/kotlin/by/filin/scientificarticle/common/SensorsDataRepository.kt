package by.filin.scientificarticle.common

import by.filin.scientificarticle.common.sensors.Sensor
import java.time.Instant

interface SensorsDataRepository {
    fun insertData(sensorCode: String, sensor: Sensor, temperatureValue: Double, time: Instant)
}