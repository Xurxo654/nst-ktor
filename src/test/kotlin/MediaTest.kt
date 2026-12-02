package nst.api

import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.header
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.request
import io.ktor.client.request.setBody
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.testing.testApplication
import nst.api.models.Media
import nst.api.models.MediaCreateRequest
import nst.api.models.MediaType
import nst.api.models.MediaUpdateRequest
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertEquals

class MediaTest {

    @Test
    fun `should get media by id`() = testApplication {
        application {
            configureTestApp()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val response = client.get("/media/media1")
        assertEquals(HttpStatusCode.OK, response.status)
        val expected = Media(
            "media1",
            MediaType.IMAGE,
            "/GW-125347.jpg",
            "media1",
            7
        )
        val actual = response.body<Media>()
        assertEquals(expected, actual)
    }

    @Test
    fun `should get all media`() = testApplication {
        application {
            configureTestApp()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val response = client.get("/media")
        assertEquals(HttpStatusCode.OK, response.status)
        val expected = listOf(
            Media(
            "media1",
            MediaType.IMAGE,
            "/GW-125347.jpg",
            "media1",
            7
            ),Media(
            "media2",
            MediaType.GIF,
            "/WY-14572.gif",
            "media2",
            6
        ))
        val actual = response.body<List<Media>>()
        assertEquals(expected, actual)
    }

    @Test
    fun `should create media`() = testApplication {
        application {
            configureTestApp()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val request = MediaCreateRequest("clip", "/GW-753.mp4", "url")
        val response = client.post("/media") {
            header(HttpHeaders.ContentType, ContentType.Application.Json)
            setBody(request)
        }
        assertEquals(HttpStatusCode.Created, response.status)
        val expected = Media(
            "media3",
            MediaType.CLIP,
            "/GW-753.mp4",
            "url",
            null
        )
        val media = response.body<List<Media>>()
        assertContains(media, expected)
    }

    @Test
    fun `should return bad request when mediatype is invalid`() = testApplication {
        application {
            configureTestApp()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val request = MediaCreateRequest("Video", "/GW-753.mp4", "url")
        val response = client.post("/media") {
            header(HttpHeaders.ContentType, ContentType.Application.Json)
            setBody(request)
        }
        assertEquals(HttpStatusCode.BadRequest, response.status)
    }

    @Test
    fun `should update media`() = testApplication {
        application {
            configureTestApp()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val response = client.patch("/media/media1") {
            header(HttpHeaders.ContentType, ContentType.Application.Json)
            setBody(MediaUpdateRequest(10))
        }
        assertEquals(HttpStatusCode.OK, response.status)
        val getResponse = client.get("/media/media1")
        assertEquals(HttpStatusCode.OK, getResponse.status)
        val expected = Media(
            "media1",
            MediaType.IMAGE,
            "/GW-125347.jpg",
            "media1",
            10
        )
        assertEquals(expected, response.body<Media>())
    }

    @Test
    fun `should delete media`() = testApplication {
        application {
            configureTestApp()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val response = client.delete("/media/media1")
        assertEquals(HttpStatusCode.NoContent, response.status)
        val getResponse = client.get("/media/media1")
        assertEquals(HttpStatusCode.NotFound, getResponse.status)
    }
}