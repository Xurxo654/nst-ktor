package nst.api.models

import kotlinx.serialization.Serializable

enum class MediaType {
    CLIP, GIF, IMAGE
}

@Serializable
data class Media(
    val id: String,
    val type: MediaType,
    val originalName: String,
    val url: String,
    val rating: Int?,
    val reviewed: Boolean = false
)

@Serializable
data class MediaCreateRequest(
    val type: String,
    val originalName: String,
    val url: String,
)

@Serializable
data class MediaUpdateRequest(val rating: Int?)