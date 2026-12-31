package nst.api.repositories

import nst.api.models.Person
import nst.api.models.PersonCreateRequest
import nst.api.models.PersonUpdateRequest

interface PeopleRepository {
    suspend fun createPerson(request: PersonCreateRequest)
    suspend fun getAllPeople(): List<Person>
    suspend fun getPerson(id: Long): Person?
    suspend fun updatePerson(id: Long, request: PersonUpdateRequest)
    suspend fun deletePerson(id: Long)
}