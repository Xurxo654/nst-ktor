package nst.api

import io.ktor.client.call.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.client.request.forms.MultiPartFormDataContent
import io.ktor.client.request.forms.formData
import io.ktor.client.statement.readRawBytes
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.testing.*
import nst.api.models.Media
import nst.api.models.MediaCreateRequest
import nst.api.models.MediaType
import nst.api.models.MediaUpdateRequest
import java.io.File
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertContentEquals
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
        val response = client.get("/media/bbd10a73-419e-47eb-81d2-8e727ef6e1ad")
        assertEquals(HttpStatusCode.OK, response.status)
        val expected = Media(
            "bbd10a73-419e-47eb-81d2-8e727ef6e1ad",
            MediaType.IMAGE,
            "/GW-125347.jpg",
            "bbd10a73-419e-47eb-81d2-8e727ef6e1ad.jpg",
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
                "bbd10a73-419e-47eb-81d2-8e727ef6e1ad",
                MediaType.IMAGE,
                "/GW-125347.jpg",
                "bbd10a73-419e-47eb-81d2-8e727ef6e1ad.jpg",
                7
            ),Media(
                "d9be2a34-bfcc-4e4e-af57-51318a6509d4",
                MediaType.GIF,
                "/WY-14572.gif",
                "d9be2a34-bfcc-4e4e-af57-51318a6509d4",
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
        val fileBytes = this::class.java.classLoader
            .getResourceAsStream("images/mmtest.webp")!!
            .use { it.readBytes() }

        val response = client.post("/media") {
            setBody(
                MultiPartFormDataContent(
                    formData {
                        append("mediaType", "IMAGE")
                        append("file", fileBytes,
                            Headers.build {
                                append(HttpHeaders.ContentType, "image/webp")
                                append(HttpHeaders.ContentDisposition, "filename=\"mmtest.webp\"")
                            })
                    }
                )
            )
        }
        assertEquals(HttpStatusCode.Created, response.status)
        val id = response.body<String>()
        val response2 = client.get("/images/$id.webp")
        val actual = response2.readRawBytes()
        assertContentEquals(fileBytes, actual)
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
        val fileBytes = this::class.java.classLoader
            .getResourceAsStream("images/mmtest.webp")!!
            .use { it.readBytes() }

        val response = client.post("/media") {
            setBody(
                MultiPartFormDataContent(
                    formData {
                        append("mediaType", "IMAGET")
                        append("file", fileBytes,
                            Headers.build {
                                append(HttpHeaders.ContentType, "image/webp")
                                append(HttpHeaders.ContentDisposition, "filename=\"mmtest.webp\"")
                            })
                    }
                )
            )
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
        val response = client.patch("/media/bbd10a73-419e-47eb-81d2-8e727ef6e1ad") {
            header(HttpHeaders.ContentType, ContentType.Application.Json)
            setBody(MediaUpdateRequest(10))
        }
        assertEquals(HttpStatusCode.OK, response.status)
        val getResponse = client.get("/media/bbd10a73-419e-47eb-81d2-8e727ef6e1ad")
        assertEquals(HttpStatusCode.OK, getResponse.status)
        val expected = Media(
            "bbd10a73-419e-47eb-81d2-8e727ef6e1ad",
            MediaType.IMAGE,
            "/GW-125347.jpg",
            "bbd10a73-419e-47eb-81d2-8e727ef6e1ad.jpg",
            10
        )
        assertEquals(expected, getResponse.body<Media>())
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