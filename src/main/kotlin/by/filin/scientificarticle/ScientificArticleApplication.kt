package by.filin.scientificarticle

import by.filin.scientificarticle.clients.mqtt.common.MqttConfig
import by.filin.scientificarticle.common.influx.InfluxConfig
import by.filin.scientificarticle.common.sensors.SensorsConfig
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.context.properties.EnableConfigurationProperties
import org.springframework.boot.runApplication

@SpringBootApplication
@EnableConfigurationProperties(
    InfluxConfig::class,
    SensorsConfig::class,
    MqttConfig::class,
)
class ScientificArticleApplication

fun main(args: Array<String>) {
    runApplication<ScientificArticleApplication>(*args)
}
