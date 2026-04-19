package by.filin.scientificarticle.solution.service

import by.filin.scientificarticle.common.sensors.SensorsConfig
import by.filin.scientificarticle.solution.common.MqttConfig
import org.apache.logging.log4j.kotlin.Logging
import org.springframework.stereotype.Component

@Component
class MqttDispatcher(
    private val mqttConfig: MqttConfig,
    private val sensorsConfig: SensorsConfig,
    handlers: List<TopicMessageHandler>
) {
    companion object : Logging
    private val handlersByType = handlers

    fun dispatch(topic: String, payload: String) {
        val shortTopic = topic.removePrefix("/${mqttConfig.topicPrefix}/")

        val sensor = sensorsConfig.sensors[shortTopic]
            ?: run {
                logger.warn("Unknown topic: $topic")
                return
            }

        val handler = handlersByType.firstOrNull {
            it.supports(sensor.type)
        } ?: run {
            logger.warn("No handler for ${sensor.type}")
            return
        }

        handler.handle(
            sensorCode = shortTopic,
            sensor = sensor,
            payload = payload
        )
    }

}