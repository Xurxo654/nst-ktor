package nst.api.routes

import io.ktor.http.*
import io.ktor.http.content.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.utils.io.*
import kotlinx.io.readByteArray
import kotlinx.serialization.SerializationException
import nst.api.models.Media
import nst.api.models.MediaType
import nst.api.models.MediaUpdateRequest
import nst.api.repositories.MediaRepository
import nst.api.services.StorageService
import java.util.*


fun Route.mediaRoutes() {
    val mediaRepository = MediaRepository()
    val storageService = StorageService("C:\\nst-dev\\media")
    route("/media") {
        get {
            call.respond(mediaRepository.getMedia())
        }
        get("/{id}") {
            val id = call.parameters["id"]?:return@get call.respond(HttpStatusCode.BadRequest)
            val media = mediaRepository.getMediaById(id) ?: return@get call.respond(HttpStatusCode.NotFound)
            call.respond(media)
        }
        post {
            var requestType: MediaType? = null
            var mediaFile: ByteArray? = null
            var filename: String? = null
            val multipart = call.receiveMultipart()

            multipart.forEachPart { part ->
                when (part) {
                    is PartData.FormItem -> if (part.name == "mediaType") {
                        val value = part.value.trim()
                        if (value.isNotBlank()) {
                            requestType = MediaType.entries.firstOrNull { it.name == value }
                        }
                    }
                    is PartData.FileItem -> if (part.name == "file") {
                        filename = part.originalFileName
                        mediaFile = part.provider().toByteArray()
                    }
                    else -> {}
                }
                part.release()
            }
            if (mediaFile == null || requestType == null)  return@post call.respond(HttpStatusCode.BadRequest)
            val ext = filename?.substringAfterLast('.', missingDelimiterValue = "")
            if (filename == null || !listOf("webp", "jpg", "gif", "mp4").contains(ext)) return@post call.respond(HttpStatusCode.BadRequest)

            try {
                val id = UUID.randomUUID().toString()
                val media = Media(
                    id = id,
                    type = requestType!!,
                    originalName = filename!!,
                    url = "$id.$ext",
                    rating = null
                )
                mediaRepository.addMedia(media)
                storageService.putMedia("$id.$ext", mediaFile)

                call.respond(HttpStatusCode.Created, id)
            } catch (_: SerializationException) {
                call.respond(HttpStatusCode.BadRequest)
            } catch(_: IllegalArgumentException) {
                call.respond(HttpStatusCode.BadRequest)
            }
        }
        patch("/{id}") {
            try {
                val id = call.parameters["id"] ?: return@patch call.respond(HttpStatusCode.BadRequest)
                val request = call.receive<MediaUpdateRequest>()
                mediaRepository.updateMedia(id, request)
                call.respond(HttpStatusCode.OK)
            } catch (_: SerializationException) {
                call.respond(HttpStatusCode.BadRequest)
            }
        }
        delete("/{id}") {
            val id = call.parameters["id"] ?: return@delete call.respond(HttpStatusCode.BadRequest)
            mediaRepository.removeMedia(id)
            call.respond(HttpStatusCode.NoContent)
        }
    }
}