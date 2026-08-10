package com.mintlab.minttalk.feature.chatdetail

import com.mintlab.coreinject.IntoSet
import com.mintlab.coreinject.Module
import com.mintlab.coreinject.Provides
import com.mintlab.minttalk.frontend.navigation.api.NavEntryContributor

@Module
interface ChatDetailModule {
    @Provides
    @IntoSet
    fun bindChatDetailNavContributor(impl: ChatDetailNavContributor): NavEntryContributor = impl
}
