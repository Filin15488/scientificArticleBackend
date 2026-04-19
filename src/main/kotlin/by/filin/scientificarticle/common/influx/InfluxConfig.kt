package by.filin.scientificarticle.common.influx

import org.springframework.boot.context.properties.ConfigurationProperties

@ConfigurationProperties(prefix = "influx")
data class InfluxConfig(
    val token: String,
    val bucket: String,
    val org: String,
    val url: String,
)