package com.mintlab.minttalk.server.chat.controller.impl

import com.mintlab.minttalk.server.chat.service.api.ChatService
import com.mintlab.minttalk.server.core.Controller
import io.ktor.server.application.Application
import io.ktor.server.response.respond
import io.ktor.server.routing.get
import io.ktor.server.routing.routing
import me.tatarka.inject.annotations.Inject

@Inject
class ChatController(private val chatService: ChatService) : Controller {
    override fun Application.install() {
        routing {
            get("/chat/messages") {
                call.respond(chatService.getMessages())
            }
        }
    }
}
