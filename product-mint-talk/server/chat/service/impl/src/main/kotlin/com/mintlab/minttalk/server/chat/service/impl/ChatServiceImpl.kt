package com.mintlab.minttalk.server.chat.service.impl

import com.mintlab.minttalk.model.chat.Message
import com.mintlab.minttalk.server.chat.infrastructure.api.ChatRepository
import com.mintlab.minttalk.server.chat.service.api.ChatService
import me.tatarka.inject.annotations.Inject

@Inject
class ChatServiceImpl(private val repository: ChatRepository) : ChatService {
    override suspend fun getMessages(): List<Message> = repository.findMessages()
}
