package nst.api

import io.ktor.server.application.*
import io.ktor.server.routing.*
import io.ktor.server.http.content.*
import io.ktor.server.plugins.di.dependencies
import nst.api.repositories.SceneRepository
import nst.api.repositories.StudioRepository
import nst.api.routes.imageRoutes
import nst.api.routes.mediaRoutes
import nst.api.routes.peopleRoutes
import nst.api.routes.sceneRoutes
import nst.api.routes.studioRoutes
import nst.api.routes.tagRoutes

suspend fun Application.configureRouting() {
    val sceneRepository = dependencies.resolve<SceneRepository>()
    val studioRepository = dependencies.resolve<StudioRepository>()

    routing {
        studioRoutes(studioRepository)
        sceneRoutes(sceneRepository, studioRepository)
        peopleRoutes()
        mediaRoutes()
        tagRoutes()
        imageRoutes()
        staticResources("/static", "static")
    }
}