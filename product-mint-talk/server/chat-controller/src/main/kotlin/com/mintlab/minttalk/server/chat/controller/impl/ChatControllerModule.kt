package com.mintlab.minttalk.server.chat.controller.impl

import com.mintlab.coreinject.IntoSet
import com.mintlab.coreinject.Module
import com.mintlab.coreinject.Provides
import com.mintlab.minttalk.server.core.Controller

@Module
interface ChatControllerModule {
    @Provides
    @IntoSet
    fun bindChatController(impl: ChatController): Controller = impl
}
