package by.filin.scientificarticle.common.sensors

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties
open class SensorsConfig (
    val sensors: Map<String, Sensor>
)

data class Sensor(
    val model: String,
    val type: SensorType,
    val location: String,
)