package nst.api

import io.ktor.client.call.body
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.statement.content
import io.ktor.http.HttpStatusCode
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.testing.testApplication
import nst.api.models.Tag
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
        assertEquals(response.status, HttpStatusCode.OK)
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
        assertEquals(response.status, HttpStatusCode.OK)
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
    }
}