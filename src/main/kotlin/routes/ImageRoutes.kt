package nst.api.routes

import io.ktor.http.ContentDisposition
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.server.http.content.resolveResource
import io.ktor.server.response.header
import io.ktor.server.response.respond
import io.ktor.server.response.respondBytes
import io.ktor.server.response.respondFile
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.route
import nst.api.services.StorageService

fun Route.imageRoutes() {
    val storageService = StorageService("C:/nst-dev/media")
    route("/images") {
        get("/{id}") {
            val id = call.parameters["id"] ?: return@get call.respond(HttpStatusCode.BadRequest)
            val image = storageService.getMedia(id) ?: return@get call.respond(HttpStatusCode.NotFound)
            call.response.header(
                HttpHeaders.ContentDisposition,
                ContentDisposition.Attachment.withParameter(
                    ContentDisposition.Parameters.FileName, id
                ).toString()
            )
            call.respondBytes(image)
        }
    }
}