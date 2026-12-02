package nst.api.routes

import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import kotlinx.serialization.SerializationException
import nst.api.models.Media
import nst.api.models.MediaCreateRequest
import nst.api.models.MediaType
import nst.api.models.MediaUpdateRequest


fun Route.mediaRoutes() {
    val mediaList = mutableListOf<Media>(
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
        )
    )
    route("/media") {
        get {
            call.respond(mediaList.toList())
        }
        get("/{id}") {
            val id = call.parameters["id"]?:return@get call.respond(HttpStatusCode.BadRequest)
            val media = mediaList.find { media -> media.id == id } ?: return@get call.respond(HttpStatusCode.NotFound)
            call.respond(media)
        }
        post {
            try {
                val request = call.receive<MediaCreateRequest>()
                val type = MediaType.valueOf(request.type)
                val id = mediaList.maxBy { it.id }.id.filter { it.isDigit() }.toInt() + 1
                val media = Media(
                    id ="media$id",
                    type = type,
                    originalName = request.originalName,
                    url = "media$id",
                    rating = null
                )
                mediaList.add(media)
                call.respond(HttpStatusCode.Created)
            } catch (_: SerializationException) {
                call.respond(HttpStatusCode.BadRequest)
            } catch(_: IllegalArgumentException) {
                call.respond(HttpStatusCode.BadRequest)
            }
        }
        patch("/{id}") {
            try {
                val id = call.parameters["id"] ?: return@patch call.respond(HttpStatusCode.BadRequest)
                val request = call.receive<MediaUpdateRequest>()
                val original =
                    mediaList.find { media -> media.id == id } ?: return@patch call.respond(HttpStatusCode.NotFound)
                val updated = original.copy(rating = request.rating)
                mediaList.removeIf { media -> media.id == id }
                mediaList.add(updated)
                call.respond(HttpStatusCode.OK)
            } catch (_: SerializationException) {
                call.respond(HttpStatusCode.BadRequest)
            }
        }
        delete("/{id}") {
            val id = call.parameters["id"] ?: return@delete call.respond(HttpStatusCode.BadRequest)
            mediaList.removeIf { media -> media.id == id }
            call.respond(HttpStatusCode.NoContent)
        }
    }
}