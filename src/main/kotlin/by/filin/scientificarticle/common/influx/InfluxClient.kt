package by.filin.scientificarticle.common.influx

import by.filin.scientificarticle.common.sensors.Sensor
import by.filin.scientificarticle.common.sensors.SensorType
import by.filin.scientificarticle.common.sensors.model.TemperatureRecord
import com.influxdb.client.domain.WritePrecision
import com.influxdb.client.kotlin.InfluxDBClientKotlinFactory
import org.springframework.stereotype.Component
import java.time.Instant

@Component
class InfluxClient(
    influxConfig: InfluxConfig
) {
    private val client = InfluxDBClientKotlinFactory.create(
        url = influxConfig.url,
        token = influxConfig.token.toCharArray(),
        org = influxConfig.org,
        bucket = influxConfig.bucket,
    )
    private val writeApi = client.getWriteKotlinApi()

    suspend fun insertData(sensorCode: String, sensor: Sensor, temperatureValue: Double, time: Instant) {
        client.use {
            when(sensor.type) {
                SensorType.TEMPERATURE -> {
                    val temperatureRecord = TemperatureRecord(
                        sensorCode = sensorCode,
                        model = sensor.model,
                        location = sensor.location,
                        temperatureValue = temperatureValue,
                        time = time
                    )
                    writeApi.writeMeasurement(temperatureRecord, WritePrecision.NS)
                }
            }

        }
    }
}