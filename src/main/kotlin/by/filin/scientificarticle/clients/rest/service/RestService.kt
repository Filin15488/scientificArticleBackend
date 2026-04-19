package by.filin.scientificarticle.clients.rest.service

import by.filin.scientificarticle.clients.rest.model.UploadTemperatureRequest
import by.filin.scientificarticle.common.SensorsDataRepository
import by.filin.scientificarticle.common.sensors.SensorsConfig
import kotlinx.coroutines.runBlocking
import org.apache.logging.log4j.kotlin.Logging
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.stereotype.Service
import java.time.Instant

@Service
class RestService(
    @Qualifier("influxRepository")
    private val influx: SensorsDataRepository,
    private val sensorsConfig: SensorsConfig
) {

    companion object : Logging

    fun uploadTemperature(request: UploadTemperatureRequest) {
        val sensor = sensorsConfig.sensors[request.sensorCode]
        logger.info("${request.sensorCode} send request $request")
        sensor?.let {
            runBlocking {
                influx.insertData(
                    sensorCode = request.sensorCode,
                    sensor = it,
                    temperatureValue = request.value,
                    time = Instant.now()
                )
            }
        } ?: run {
            logger.info("Sensor ${request.sensorCode} not found")
        }
    }
}