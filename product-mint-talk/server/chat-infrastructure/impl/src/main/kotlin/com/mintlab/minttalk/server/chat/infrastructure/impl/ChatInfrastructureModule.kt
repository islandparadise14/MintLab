package com.mintlab.minttalk.server.chat.infrastructure.impl

import com.mintlab.coreinject.Module
import com.mintlab.coreinject.Provides
import com.mintlab.minttalk.server.chat.infrastructure.api.ChatRepository

@Module
interface ChatInfrastructureModule {
    @Provides
    fun bindChatRepository(impl: ChatRepositoryImpl): ChatRepository = impl
}
