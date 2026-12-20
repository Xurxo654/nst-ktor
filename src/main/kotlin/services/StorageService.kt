package nst.api.services

import java.io.File
import java.nio.file.Files
import java.nio.file.Paths

class StorageService(val rootDir: String) {
    init {
        Files.createDirectories(Paths.get(rootDir))
    }
    fun putMedia(fileName: String, media: ByteArray) {
        File("$rootDir/$fileName").writeBytes(media)
    }

    fun getMedia(fileName: String): ByteArray? {
        val file = File("$rootDir/$fileName")
        if (file.exists()) {
            return file.readBytes()
        }
        val fallback = javaClass.classLoader.getResourceAsStream("static/DNF/1-1.png")
        if (fallback != null) {
            return fallback.readBytes()
        }
        return null
    }
}