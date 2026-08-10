package com.mintlab.minttalk.server.user.controller.impl

import com.mintlab.minttalk.server.core.Controller
import com.mintlab.minttalk.server.user.service.api.UserService
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.routing
import me.tatarka.inject.annotations.Inject

@Inject
class UserController(private val userService: UserService) : Controller {
    override fun Application.install() {
        routing {
            get("/users") {
                call.respond(userService.getUsers())
            }
            get("/users/{id}") {
                val id = call.parameters["id"] ?: return@get call.respond(HttpStatusCode.BadRequest)
                val user = userService.getUser(id)
                if (user != null) call.respond(user) else call.respond(HttpStatusCode.NotFound)
            }
        }
    }
}
