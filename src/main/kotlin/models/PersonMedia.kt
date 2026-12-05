package nst.api.models

data class PersonMedia(
    val id: String,
    val mediaId: String,
    val personId: Long? = null,
)

data class PersonMediaCreateRequest(
    val mediaId: String,
    val personId: Long?,
)