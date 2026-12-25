package nst.api

import io.ktor.server.application.Application
import org.jetbrains.exposed.v1.jdbc.Database

suspend fun Application.configureExposed() {
    Database.connect(
        url = "jdbc:postgresql://10.10.42.4:5432/nst_ktor_dev",
        user = "xurxo",
        password = "Duc1299Pani",
    )
}