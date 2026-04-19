package by.filin.scientificarticle.clients.mqtt.common

import by.filin.scientificarticle.clients.mqtt.model.TopicAction
import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "mqtt")
data class MqttConfig(
    val clientId: String,
    val url: String,
    val port: Int,
    val username: String,
    val password: String,

    val qos: Int = 1,
    val topicPrefix: String,
    val topics: List<MqttTopic>,
)

data class MqttTopic(
    val topicName: String,
    val action: TopicAction
)