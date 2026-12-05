package nst.api.routes

import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import kotlinx.serialization.SerializationException
import nst.api.models.Tag
import nst.api.models.TagCreateRequest

fun Route.tagRoutes() {
    val tags = mutableListOf(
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
    route("/tags") {
        get {
            call.respond(tags)
        }
        get("/{id}") {
            val id = call.parameters["id"]?.toLong()?: return@get call.respond(HttpStatusCode.BadRequest)
            val tag = tags.find { it.id == id } ?: return@get call.respond(HttpStatusCode.NotFound)
            call.respond(tag)
        }
        get("/byCategory/{category}") {
            val category = call.parameters["category"] ?: return@get call.respond(HttpStatusCode.BadRequest)
            val filtered = tags.filter { it.category == category }
            call.respond(filtered)
        }
        post {
            try {
                val request = call.receive<TagCreateRequest>()
                val id = tags.maxBy { it.id }.id + 1
                val tag = Tag(id, request.name, request.category)
                tags.add(tag)
                call.respond(HttpStatusCode.Created)
            } catch (_: SerializationException) {
                call.respond(HttpStatusCode.BadRequest)
            }
        }
        delete("/{id}") {
            val id = call.parameters["id"]?.toLong()?: return@delete call.respond(HttpStatusCode.BadRequest)
            tags.removeIf { it.id == id }
            call.respond(HttpStatusCode.NoContent)
        }
    }
}