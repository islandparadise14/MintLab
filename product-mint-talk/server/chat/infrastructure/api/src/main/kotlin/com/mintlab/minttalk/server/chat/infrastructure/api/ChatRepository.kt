package com.mintlab.minttalk.server.chat.infrastructure.api

import com.mintlab.minttalk.model.chat.Message

interface ChatRepository {
    suspend fun findMessages(): List<Message>
}
