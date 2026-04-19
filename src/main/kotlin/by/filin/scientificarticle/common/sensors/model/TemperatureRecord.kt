package by.filin.scientificarticle.common.sensors.model

import com.influxdb.annotations.Column
import com.influxdb.annotations.Measurement
import java.time.Instant

@Measurement(name = "temperature")
data class TemperatureRecord(
    @Column(tag = true) val sensorCode: String,
    @Column(tag = true) val model: String,
    @Column(tag = true) val location: String,
    @Column val temperatureValue: Double,
    @Column(timestamp = true) val time: Instant
)
