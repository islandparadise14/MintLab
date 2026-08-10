package com.mintlab.minttalk.server.auth.controller.impl

import com.mintlab.minttalk.model.auth.LoginRequest
import com.mintlab.minttalk.model.auth.LoginResponse
import com.mintlab.minttalk.server.auth.service.api.AuthService
import com.mintlab.minttalk.server.core.Controller
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.post
import io.ktor.server.routing.routing
import me.tatarka.inject.annotations.Inject

@Inject
class AuthController(private val authService: AuthService) : Controller {
    override fun Application.install() {
        routing {
            post("/auth/login") {
                val req = call.receive<LoginRequest>()
                val token = authService.login(req.username, req.password)
                if (token != null) {
                    call.respond(LoginResponse(token))
                } else {
                    call.respond(HttpStatusCode.Unauthorized)
                }
            }
        }
    }
}
