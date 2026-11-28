package nst.api.models

import kotlinx.serialization.Serializable

@Serializable
data class Person(
    val id: Long,
    val name: String,
    val birthDate: String?,
    val birthCountry: String?,
    val heightCM: Int?,
    val eyeColor: String?
)

@Serializable
data class PersonCreateRequest(
    val name: String,
    val birthDate: String?,
    val birthCountry: String?,
    val heightCM: Int?,
    val eyeColor: String?)

@Serializable
data class PersonUpdateRequest(
    val name: String?,
    val birthDate: String?,
    val birthCountry: String?,
    val heightCM: String?,
    val eyeColor: String?
)

fun Person.applyUpdate(request: PersonUpdateRequest): Person {
    val name = this.name.updateValue(request.name) ?: throw IllegalArgumentException("Name is required")
    val birthDate = this.birthDate.updateValue(request.birthDate)
    val birthCountry = this.birthCountry.updateValue(request.birthCountry)
    val heightCM = this.heightCM.toString().updateValue(request.heightCM)?.toInt()
    val eyeColor = this.eyeColor.updateValue(request.eyeColor)
    return this.copy(
        name = name,
        birthDate = birthDate,
        birthCountry = birthCountry,
        heightCM = heightCM,
        eyeColor = eyeColor
    )
}