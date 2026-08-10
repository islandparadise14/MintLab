package com.mintlab.minttalk.server.chat.service.impl

import com.mintlab.coreinject.Module
import com.mintlab.coreinject.Provides
import com.mintlab.minttalk.server.chat.service.api.ChatService

@Module
interface ChatServiceModule {
    @Provides
    fun bindChatService(impl: ChatServiceImpl): ChatService = impl
}
