package nst.api.routes

import io.ktor.http.HttpStatusCode
import io.ktor.server.plugins.NotFoundException
import io.ktor.server.plugins.di.dependencies
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.application
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.patch
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import kotlinx.serialization.SerializationException
import nst.api.models.Person
import nst.api.models.PersonCreateRequest
import nst.api.models.PersonUpdateRequest
import nst.api.models.applyUpdate
import nst.api.repositories.PeopleRepository

fun Route.peopleRoutes() {
    val repository : PeopleRepository by application.dependencies

    route("/people") {
        get {
            call.respond(repository.getAllPeople())
        }
        get("/{id}") {
            val id = call.parameters["id"]?.toLong() ?: return@get call.respond(HttpStatusCode.BadRequest)
            val person = repository.getPerson(id) ?: return@get call.respond(HttpStatusCode.NotFound)
            call.respond(person)
        }
        post {
            try {
                val request = call.receive<PersonCreateRequest>()
                repository.createPerson(request)
                call.respond(HttpStatusCode.Created)
            } catch (_: SerializationException) {
                call.respond(HttpStatusCode.BadRequest)
            }
        }
        patch("/{id}") {
            try {
                val id = call.parameters["id"]?.toLong() ?: return@patch call.respond(HttpStatusCode.BadRequest)
                val request = call.receive<PersonUpdateRequest>()
                repository.updatePerson(id, request)
                call.respond(HttpStatusCode.OK)
            } catch (_: NotFoundException){
                call.respond(HttpStatusCode.NotFound)
            }catch(_: SerializationException) {
                call.respond(HttpStatusCode.BadRequest)
            } catch (_: IllegalArgumentException) {
                call.respond(HttpStatusCode.BadRequest)
            }
        }
        delete("/{id}") {
            val id = call.parameters["id"]?.toLong() ?: return@delete call.respond(HttpStatusCode.BadRequest)
            repository.deletePerson(id)
            call.respond(HttpStatusCode.NoContent)
        }
    }
}