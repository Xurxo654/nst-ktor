package nst.api.routes

import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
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

fun Route.peopleRoutes() {
    val people = mutableListOf(
        Person(
        1,
        "Ashley Adams",
        "1996-08-07",
        "US",
        167,
        "Brown"
        ),
        Person(
            2,
            "Serena Blair",
            "1988-01-25",
            "US",
            152,
            "Green"
        ))
    route("/people") {
        get {
            call.respond(people.toList())
        }
        get("/{id}") {
            val id = call.parameters["id"]?.toLong() ?: return@get call.respond(HttpStatusCode.BadRequest)
            val person = people.find { it.id == id } ?: return@get call.respond(HttpStatusCode.NotFound)
            call.respond(person)
        }
        post {
            try {
                val request = call.receive<PersonCreateRequest>()
                val id = people.maxBy { it.id }.id + 1
                val person = Person(
                    id = id,
                    name = request.name,
                    birthDate = request.birthDate,
                    birthCountry = request.birthCountry,
                    heightCM = request.heightCM,
                    eyeColor = request.eyeColor,
                )
                people.add(person)
                call.respond(HttpStatusCode.Created)
            } catch (_: SerializationException) {
                call.respond(HttpStatusCode.BadRequest)
            }
        }
        patch("/{id}") {
            try {
                val id = call.parameters["id"]?.toLong() ?: return@patch call.respond(HttpStatusCode.BadRequest)
                val person = people.find { it.id == id } ?: return@patch call.respond(HttpStatusCode.NotFound)
                val request = call.receive<PersonUpdateRequest>()
                val updatedPerson = person.applyUpdate(request)
                people.removeAll { it.id == id }
                people.add(updatedPerson)
                call.respond(HttpStatusCode.OK)
            } catch(_: SerializationException) {
                call.respond(HttpStatusCode.BadRequest)
            } catch (_: IllegalArgumentException) {
                call.respond(HttpStatusCode.BadRequest)
            }
        }
        delete("/{id}") {
            val id = call.parameters["id"]?.toLong() ?: return@delete call.respond(HttpStatusCode.BadRequest)
            people.removeAll { it.id == id }
            call.respond(HttpStatusCode.NoContent)
        }
    }
}