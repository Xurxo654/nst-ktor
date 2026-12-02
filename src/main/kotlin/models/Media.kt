package nst.api.models

enum class MediaType {
    CLIP, GIF, IMAGE
}

data class Media(
    val id: String,
    val type: MediaType,
    val originalName: String,
    val url: String,
    val rating: Int?,
    val reviewed: Boolean = false
)

data class MediaCreateRequest(
    val type: String,
    val originalName: String,
    val url: String,
)

data class MediaUpdateRequest(val rating: Int?)