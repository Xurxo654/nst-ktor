package nst.api

import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.testing.testApplication
import nst.api.models.PersonMedia
import nst.api.models.PersonMediaCreateRequest
import kotlin.test.Test
import kotlin.test.assertEquals

class PersonMediaTest {
    @Test
    fun `should get by id`() = testApplication {
        application {
            configureTestApp()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val response = client.get("/person-media/uuid-test")
        assertEquals(HttpStatusCode.OK, response.status)
        val expected = PersonMedia("UUID-Test", "media1", 1 )
        val actual = response.body<PersonMedia>()
        assertEquals(expected, actual)
    }

    @Test
    fun `should get create PersonMedia`() = testApplication {
        application {
            configureTestApp()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val request = PersonMediaCreateRequest("media1", null)
        val response = client.post("/person-media") {
            header(HttpHeaders.ContentType, ContentType.Application.Json)
            setBody(request)
        }
        assertEquals(HttpStatusCode.Created, response.status)
    }

    @Test
    fun `should not create PersonMedia when duplicate`() = testApplication {
        application {
            configureTestApp()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val request = PersonMediaCreateRequest("media1", 1)
        val response = client.post("/person-media") {
            header(HttpHeaders.ContentType, ContentType.Application.Json)
            setBody(request)
        }
        assertEquals(HttpStatusCode.Conflict, response.status)
    }
}