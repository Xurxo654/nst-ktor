package nst.api.db

import nst.api.models.Person
import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.dao.id.LongIdTable
import org.jetbrains.exposed.v1.dao.LongEntity
import org.jetbrains.exposed.v1.dao.LongEntityClass
import org.jetbrains.exposed.v1.datetime.datetime

object PersonTable : LongIdTable("people") {
    val name = varchar("name", 50)
    val birthDate = datetime("birth_date").nullable()
    val birthCountry = varchar("birth_country", 50).nullable()
    val heightCM = integer("height_cm").nullable()
    val eyeColor = varchar("eye_color", 255).nullable()
}

class PersonDAO(id: EntityID<Long>) : LongEntity(id) {

    companion object : LongEntityClass<PersonDAO>(PersonTable)

    var name by PersonTable.name
    var birthDate by PersonTable.birthDate
    var birthCountry by PersonTable.birthCountry
    var heightCM by PersonTable.heightCM
    val eyeColor by PersonTable.eyeColor
}

fun PersonDAO.toPerson() = Person(
    id.value,
    name,
    birthDate.toString(),
    birthCountry,
    heightCM,
    eyeColor
)