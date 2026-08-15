package com.mintlab.minttalk.client.feature.chatdetail.impl

import com.mintlab.coreinject.IntoSet
import com.mintlab.coreinject.Module
import com.mintlab.coreinject.Provides
import com.mintlab.minttalk.client.navigation.api.NavEntryContributor

@Module
interface ChatDetailModule {
    @Provides
    @IntoSet
    fun bindChatDetailNavContributor(impl: ChatDetailNavContributor): NavEntryContributor = impl
}
