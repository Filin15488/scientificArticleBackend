package by.filin.scientificarticle.solution.service

import org.eclipse.paho.client.mqttv3.IMqttDeliveryToken
import org.eclipse.paho.client.mqttv3.MqttCallback
import org.eclipse.paho.client.mqttv3.MqttMessage
import org.springframework.stereotype.Component

@Component
class MqttClientCallback(
    private val dispatcher: MqttDispatcher
) : MqttCallback {
    override fun connectionLost(cause: Throwable?) {}

    override fun deliveryComplete(token: IMqttDeliveryToken?) {}

    override fun messageArrived(topic: String?, message: MqttMessage?) {
        if (topic == null || message == null) return

        val payload = String(message.payload)

        dispatcher.dispatch(topic, payload)
    }
}