package by.filin.scientificarticle.clients.rest.api

import by.filin.scientificarticle.clients.rest.model.UploadTemperatureRequest
import by.filin.scientificarticle.clients.rest.service.RestService
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/v1/sensor")
class RestController(
    private val restService: RestService,
) {

    @PostMapping("/temperature")
    fun uploadTemperature(
         @RequestBody uploadTemperatureRequest: UploadTemperatureRequest
    ) = ResponseEntity.ok(restService.uploadTemperature(uploadTemperatureRequest))

}