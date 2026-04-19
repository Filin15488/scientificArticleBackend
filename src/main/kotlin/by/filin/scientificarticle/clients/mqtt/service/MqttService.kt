package by.filin.scientificarticle.clients.mqtt.service

import by.filin.scientificarticle.clients.mqtt.common.MqttConfig
import by.filin.scientificarticle.clients.mqtt.model.TopicAction
import jakarta.annotation.PostConstruct
import jakarta.annotation.PreDestroy
import org.apache.logging.log4j.kotlin.Logging
import org.eclipse.paho.client.mqttv3.MqttClient
import org.eclipse.paho.client.mqttv3.MqttConnectOptions
import org.eclipse.paho.client.mqttv3.MqttMessage
import org.springframework.stereotype.Service
import java.nio.charset.StandardCharsets

@Service
class MqttService(
    private val config: MqttConfig,
    private val mqttDispatcher: MqttDispatcher,
) {
    companion object : Logging

    private lateinit var client: MqttClient

    @PostConstruct
    fun connect() {
        val brokerUrl = "tcp://${config.url}:${config.port}"
        client = MqttClient(brokerUrl, config.clientId)

        val options = MqttConnectOptions().apply {
            isAutomaticReconnect = true
            isCleanSession = true

            if (config.username.isNotBlank()) {
                userName = config.username.trim()
            }
            if (config.password.isNotBlank()) {
                password = config.password.trim().toCharArray()
            }
        }


        client.setCallback(mqttDispatcher)

        client.connect(options)
        subscribeToTopics()
        logger.info("Connected to mqtt client")

    }

    private fun subscribeToTopics() {
        logger.info("Subscribing to topics:")
        config.topics.forEach { topic ->
            println("\t- ${topic.topicName}")
            when (topic.action) {
                TopicAction.SUBSCRIBE -> {
                    client.subscribe("/${config.topicPrefix}/${topic.topicName}")
                }
                TopicAction.PUBLISH -> {}
            }
        }
    }

    fun subscribe(topic: String) {
        client.subscribe(topic, config.qos)
    }

    fun publish(topic: String, payload: String, retained: Boolean = false) {
        val msg = MqttMessage(payload.toByteArray(StandardCharsets.UTF_8)).apply {
            qos = config.qos
            isRetained = retained
        }

        client.publish(topic, msg)
    }

    @PreDestroy
    fun disconnect() {
        if (::client.isInitialized && client.isConnected) {
            client.disconnect()
            client.close()
        }
    }
}