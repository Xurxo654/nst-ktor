package nst.api.models

data class SceneDAO (
    val id : Long,
    val title: String,
    val studioCode: String,
    val description: String?,
    val rating: Int?,
    val releaseDate: String?
) {
}

fun SceneDAO.applyChanges(update: SceneUpdateRequest): SceneDAO {
    val description = this.description.updateValue(update.description)
    val rating = this.rating.toString().updateValue(update.rating)?.toInt()
    val releaseDate = this.releaseDate.updateValue(update.releaseDate)
    return this.copy(description = description, rating = rating, releaseDate = releaseDate)
}