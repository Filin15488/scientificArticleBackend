package by.filin.scientificarticle.common.influx

import com.influxdb.client.domain.WritePrecision
import com.influxdb.client.kotlin.InfluxDBClientKotlinFactory
import com.influxdb.client.write.Point
import kotlinx.coroutines.runBlocking
import org.springframework.stereotype.Component
import java.time.Instant
import kotlin.random.Random

@Component
class InfluxClient(
    influxConfig: InfluxConfig
) {
    private val client = InfluxDBClientKotlinFactory.create(
        url = influxConfig.url,
        token = influxConfig.token.toCharArray(),
        org = influxConfig.org,
        bucket = influxConfig.bucket,
    )
    private val writeApi = client.getWriteKotlinApi()

//    TODO: remove this later
    fun insertTestData(offset: Long) {
        client.use {
            val point = Point.measurement("DHT11")
                .addTag("sensor_id", "1")
                .addTag("location", "room1")
                .addField("temperature", Random.nextDouble(0.0, 100.0))
                .addField("humidity", Random.nextDouble(0.0, 100.0))
                .time(Instant.now().plusSeconds(offset), WritePrecision.NS);
            runBlocking {
                writeApi.writePoint(point)
            }
        }

    }

//    fun insert

}