package by.filin.scientificarticle.solution.service

import by.filin.scientificarticle.common.SensorsDataRepository
import by.filin.scientificarticle.common.sensors.Sensor
import by.filin.scientificarticle.common.sensors.SensorType
import org.apache.logging.log4j.kotlin.logger
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.stereotype.Component
import java.time.Instant

@Component
class TemperatureSensorHandler(
    @Qualifier("influxRepository")
    private val influx: SensorsDataRepository
) : TopicMessageHandler {

    override fun supports(sensorType: SensorType): Boolean =
        sensorType == SensorType.TEMPERATURE


    override fun handle(sensorCode: String, sensor: Sensor, payload: String) {
        payload.toDoubleOrNull()?.let {
            influx.insertData(
                sensorCode = sensorCode,
                sensor = sensor,
                temperatureValue = it,
                time = Instant.now()
            )
        } ?: run { logger.error { "Invalid temperature value[$sensorCode]: $payload " } }
        logger.info { "Temperature sensor $sensorCode send payload: $payload " }
    }
}