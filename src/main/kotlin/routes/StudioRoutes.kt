package nst.api.routes

import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import kotlinx.serialization.SerializationException
import nst.api.FormError
import nst.api.ErrorReason
import nst.api.FieldError
import nst.api.models.Studio
import nst.api.repositories.StudioRepository

fun Route.studioRoutes(repository: StudioRepository) {

    route("/studios") {
        get {
            val studios = repository.allStudios()
            call.respond(studios)
        }
        get("/{id}") {
            val code = call.parameters["id"]?: ""
            val studio = repository.getStudio(code) ?: return@get call.respond(HttpStatusCode.NotFound)
            call.respond(studio)
        }
        post {
            try {
                val studio = call.receive<Studio>()
                val nameError = if (repository.isNameTaken(studio.name)) {
                    FieldError(
                        "name",
                        ErrorReason.ALREADY_EXISTS,
                        "Name ${studio.name} is already in use."
                    )
                } else null
                val codeError = if (repository.isCodeTaken(studio.code)) {
                    FieldError(
                        "code",
                        ErrorReason.ALREADY_EXISTS,
                        "Code ${studio.code} is already in use."
                    )
                } else null
                val errors = listOfNotNull(nameError, codeError)


                if (errors.isNotEmpty()) {
                    call.respond(
                        HttpStatusCode.Conflict,
                        FormError(
                            message = "Failed server validation.",
                            fieldErrors = errors
                        )
                    )
                    return@post
                }
                repository.addStudio(studio)
                call.respond(HttpStatusCode.Created)
            } catch (_: SerializationException) {
                println("Serialization exception")
                call.respond(HttpStatusCode.BadRequest)
            } catch (e: IllegalArgumentException) {
                println(e.message)
                call.respond(HttpStatusCode.BadRequest)
            }
        }
    }
}