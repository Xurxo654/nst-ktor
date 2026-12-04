package nst.api

import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.*
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.testing.testApplication
import nst.api.models.Tag
import nst.api.models.TagCreateRequest
import kotlin.test.Test
import kotlin.test.assertEquals

class TagTest {

    @Test
    fun `should get tag by id`() = testApplication {
        application {
            configureTestApp()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val response = client.get("/tags/1")
        assertEquals(HttpStatusCode.OK,response.status)
        val expected = Tag(
            id = 1,
            name = "Tag 1",
            category = "Category1",
        )
        val actual = response.body<Tag>()
        assertEquals(expected, actual)
    }

    @Test
    fun `should get all tags`() = testApplication {
        application {
            configureTestApp()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val response = client.get("/tags")
        assertEquals(HttpStatusCode.OK,response.status)
        val expected = listOf(
            Tag(
                id = 1,
                name = "Tag 1",
                category = "Category1",
            ),
            Tag(
                id = 2,
                name = "Tag 2",
                category = "Category2",
            )
        )
        val actual = response.body<List<Tag>>()
        assertEquals(expected, actual)
    }

    @Test
    fun `should get all tags by category`() = testApplication {
        application {
            configureTestApp()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val response = client.get("/tags/byCategory/Category2")
        assertEquals(HttpStatusCode.OK,response.status)
        val expected = listOf(
            Tag(
                id = 2,
                name = "Tag 2",
                category = "Category2",
            )
        )
        val actual = response.body<List<Tag>>()
        assertEquals(expected, actual)
    }

    @Test
    fun `should create tag`() = testApplication {
        application {
            configureTestApp()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val request = TagCreateRequest("Tag 3", "Category2")
        val response = client.post("/tags") {
            header(HttpHeaders.ContentType, ContentType.Application.Json)
            setBody(request)
        }
        assertEquals(HttpStatusCode.Created, response.status)
        val getResponse = client.get("/tags/3")
        val expected = Tag(3, "Tag 3", "Category2")
        val actual = getResponse.body<Tag>()
        assertEquals(expected, actual)
    }

    @Test
    fun `should delete tag`() = testApplication {
        application {
            configureTestApp()
        }
        val client = createClient {
            install(ContentNegotiation) {
                json()
            }
        }
        val response = client.delete("/tags/2")
        assertEquals(HttpStatusCode.NoContent,response.status)
        val getResponse = client.get("/tags/2")
        assertEquals(HttpStatusCode.NotFound,getResponse.status)
    }
}