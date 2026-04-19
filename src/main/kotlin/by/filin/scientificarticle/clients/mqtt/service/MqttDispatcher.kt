package by.filin.scientificarticle.clients.mqtt.service

import org.apache.logging.log4j.kotlin.Logging
import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken
import org.eclipse.paho.client.mqttv3.MqttCallback
import org.eclipse.paho.client.mqttv3.MqttMessage
import org.springframework.stereotype.Component
import java.nio.charset.StandardCharsets

@Component
class MqttDispatcher : MqttCallback {
    companion object : Logging

    override fun connectionLost(cause: Throwable?) {
        logger.error("MQTT connection lost: ${cause?.message}")
    }

    override fun messageArrived(topic: String?, message: MqttMessage?) {
        val payload = message?.payload
            ?.toString(StandardCharsets.UTF_8)

        logger.info("MQTT incoming [$topic] -> $payload")
    }

    override fun deliveryComplete(token: IMqttDeliveryToken?) {
    }
}