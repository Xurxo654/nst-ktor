package nst.api

import io.ktor.serialization.kotlinx.json.json
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.statement.readRawBytes
import io.ktor.http.HttpStatusCode
import io.ktor.server.testing.testApplication
import kotlin.test.Test
import kotlin.test.assertContentEquals
import kotlin.test.assertEquals

class ImageFileTest {

    @Test
    fun `should return default image`() = testApplication {
        application {
            configureTestApp()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val response = client.get("/images/123s.jpg")
        assertEquals(HttpStatusCode.OK, response.status)
        val image = response.readRawBytes()
        val expected = this::class.java.getResourceAsStream("/images/1-1.png")?.readBytes()
        assertContentEquals(expected, image)
    }
}