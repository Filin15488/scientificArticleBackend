package by.filin.scientificarticle.solution.service

import by.filin.scientificarticle.common.sensors.Sensor
import by.filin.scientificarticle.common.sensors.SensorType

interface TopicMessageHandler {
    fun supports(sensorType: SensorType): Boolean
    fun handle(sensorCode: String, sensor: Sensor, payload: String)
}