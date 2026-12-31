package nst.api.repositories

import io.ktor.server.plugins.NotFoundException
import nst.api.models.Person
import nst.api.models.PersonCreateRequest
import nst.api.models.PersonUpdateRequest
import nst.api.models.applyUpdate

class ListPeopleRepository: PeopleRepository {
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

    override suspend fun createPerson(request: PersonCreateRequest) {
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
    }

    override suspend fun getPerson(id: Long): Person? {
        return people.find { it.id == id }
    }

    override suspend fun getAllPeople(): List<Person> {
        return people.toList()
    }

    override suspend fun updatePerson(id: Long, request: PersonUpdateRequest){
        val person = people.find { it.id == id } ?: throw NotFoundException("Person not found")
        val updatedPerson = person.applyUpdate(request)
        people.removeIf { it.id == id }
        people.add(updatedPerson)
    }

    override suspend fun deletePerson(id: Long) {
        people.removeIf { it.id == id }
    }

}