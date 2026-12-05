package nst.api.models

import kotlinx.serialization.Serializable

@Serializable
data class PersonMedia(
    val id: String,
    val mediaId: String,
    val personId: Long? = null,
)

@Serializable
data class PersonMediaCreateRequest(
    val mediaId: String,
    val personId: Long?,
)

enum class HairColor{
    BLONDE, DARK_BLONDE, MEDIUM_BROWN, DARK_BROWN, BLACK, AUBURN, RED, GRAY, WHITE, EXOTIC
}

enum class HairLength{
    BALD, BUZZ, SHORT, MEDIUM, LONG, EXTRA_LONG, UNKNOWN
}

@Serializable
data class Hair(
    val color: HairColor? = null,
    val length: HairLength? = null,
    val tags: List<Tag>
)