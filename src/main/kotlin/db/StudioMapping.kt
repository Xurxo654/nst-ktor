package nst.api.db

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import nst.api.models.Studio
import org.jetbrains.exposed.v1.core.dao.id.EntityID
import org.jetbrains.exposed.v1.core.dao.id.IntIdTable
import org.jetbrains.exposed.v1.dao.IntEntity
import org.jetbrains.exposed.v1.dao.IntEntityClass
import org.jetbrains.exposed.v1.jdbc.JdbcTransaction
import org.jetbrains.exposed.v1.jdbc.transactions.inTopLevelSuspendTransaction

object StudioTable : IntIdTable("studios") {
    val name = varchar("name", 50)
    val code = varchar("code", 6)
}

class StudioDAO(id: EntityID<Int>) : IntEntity(id) {
    companion object : IntEntityClass<StudioDAO>(StudioTable)

    var name by StudioTable.name
    var code by StudioTable.code
}

suspend fun <T> withTransaction(block: suspend JdbcTransaction.() -> T): T = withContext(Dispatchers.IO) {
    inTopLevelSuspendTransaction { block() }
}

fun studioDaoToModel(dao: StudioDAO) = Studio(
    dao.name,
    dao.code
)