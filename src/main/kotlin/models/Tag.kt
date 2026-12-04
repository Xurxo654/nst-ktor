package nst.api.models

import kotlinx.serialization.Serializable

@Serializable
data class Tag(
    val id: Long,
    val name: String,
    val category: String,
)

@Serializable
data class TagCreateRequest(val name: String, val category: String)