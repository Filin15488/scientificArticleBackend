package by.filin.scientificarticle.common

import org.apache.logging.log4j.kotlin.Logging
import org.springframework.web.client.RestClient

abstract class ExternalClient(
    baseUrl: String,
    clientBuilder: RestClient.Builder = RestClient.builder(),
) {

    companion object : Logging

    protected open val restClient: RestClient = clientBuilder
        .baseUrl(baseUrl)
        .build()

}