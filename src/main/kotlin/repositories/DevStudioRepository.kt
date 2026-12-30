package nst.api.repositories

import nst.api.db.StudioDAO
import nst.api.db.StudioTable
import nst.api.db.studioDaoToModel
import nst.api.db.withTransaction
import nst.api.models.Studio
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.core.like
import org.jetbrains.exposed.v1.core.lowerCase

class DevStudioRepository: StudioRepository {
    override suspend fun addStudio(studio: Studio): Unit = withTransaction {
        StudioDAO.new {
            name = studio.name
            code = studio.code
        }
    }

    override suspend fun allStudios(): List<Studio> = withTransaction{
        StudioDAO.all().map(::studioDaoToModel)
    }

    override suspend fun getStudio(code: String): Studio? = withTransaction {
        StudioDAO
            .find { (StudioTable.code eq code) }
            .limit(1)
            .map(::studioDaoToModel)
            .firstOrNull()
    }

    override suspend fun isCodeTaken(code: String): Boolean = withTransaction {
        StudioDAO
            .find { (StudioTable.code eq code) }
            .count() > 0
    }

    override suspend fun isNameTaken(name: String): Boolean = withTransaction {
        StudioDAO
            .find { StudioTable.name.lowerCase().like("%${name.lowercase()}%") }
            .count() > 0
    }
}