package by.filin.scientificarticle.clients.rest.model

data class UploadTemperatureRequest (
    val sensorCode: String,
    val value: Double
)