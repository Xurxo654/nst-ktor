package nst.api.repositories

import nst.api.models.Media
import nst.api.models.MediaType
import nst.api.models.MediaUpdateRequest

class MediaRepository {
    val mediaList = mutableListOf(
        Media(
            "bbd10a73-419e-47eb-81d2-8e727ef6e1ad",
            MediaType.IMAGE,
            "/GW-125347.jpg",
            "bbd10a73-419e-47eb-81d2-8e727ef6e1ad.jpg",
            7
        ),Media(
            "d9be2a34-bfcc-4e4e-af57-51318a6509d4",
            MediaType.GIF,
            "/WY-14572.gif",
            "d9be2a34-bfcc-4e4e-af57-51318a6509d4",
            6
        )
    )

    fun getMedia() = mediaList.toList()

    fun getMediaById(id: String) = mediaList.find { it.id == id }

    fun addMedia(media: Media) = mediaList.add(media)

    fun updateMedia(id: String, request: MediaUpdateRequest) {
        val original = mediaList.find { it.id == id } ?: return
        val updatedMedia = original.copy(rating = request.rating)
        mediaList.remove(original)
        mediaList.add(updatedMedia)
    }

    fun removeMedia(id: String) = mediaList.removeIf { it.id == id }

}