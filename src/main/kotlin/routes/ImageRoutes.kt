package nst.api.routes

import io.ktor.http.ContentDisposition
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.server.http.content.resolveResource
import io.ktor.server.response.header
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.route

fun Route.imageRoutes() {
    route("/images") {
        get("/{id}") {
            call.response.header(
                HttpHeaders.ContentDisposition,
                ContentDisposition.Attachment.withParameter(
                    ContentDisposition.Parameters.FileName, "photo.png"
                ).toString()
            )
            val image = call.resolveResource("static/DNF/1-1.png")
            if (image != null) {
                call.respond(image)
            }
            call.respond(HttpStatusCode.NotFound)
        }
    }
}