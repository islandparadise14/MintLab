package com.mintlab.minttalk.server.chat.service.api

import com.mintlab.minttalk.model.chat.Message

interface ChatService {
    suspend fun getMessages(): List<Message>
}
