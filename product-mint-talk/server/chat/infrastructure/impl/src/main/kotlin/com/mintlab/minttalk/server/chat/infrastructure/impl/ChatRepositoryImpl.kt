package com.mintlab.minttalk.server.chat.infrastructure.impl

import com.mintlab.minttalk.model.chat.Message
import com.mintlab.minttalk.server.chat.infrastructure.api.ChatRepository
import me.tatarka.inject.annotations.Inject

@Inject
class ChatRepositoryImpl : ChatRepository {
    override suspend fun findMessages(): List<Message> = listOf(
        Message("1", "alice", "Hello"),
        Message("2", "bob", "Hi there"),
    )
}
