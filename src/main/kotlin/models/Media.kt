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