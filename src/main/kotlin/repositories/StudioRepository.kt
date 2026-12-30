package nst.api.repositories

import nst.api.models.Studio

interface StudioRepository {
    suspend fun allStudios(): List<Studio>
    suspend fun addStudio(studio: Studio)
    suspend fun getStudio(code: String): Studio?
    suspend fun isCodeTaken(code: String): Boolean
    suspend fun isNameTaken(name: String): Boolean
}