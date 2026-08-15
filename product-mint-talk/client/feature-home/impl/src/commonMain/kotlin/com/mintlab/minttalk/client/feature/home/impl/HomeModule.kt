package com.mintlab.minttalk.client.feature.home.impl

import com.mintlab.coreinject.IntoSet
import com.mintlab.coreinject.Module
import com.mintlab.coreinject.Provides
import com.mintlab.minttalk.client.navigation.api.NavEntryContributor

@Module
interface HomeModule {
    @Provides
    @IntoSet
    fun bindHomeNavContributor(impl: HomeNavContributor): NavEntryContributor = impl
}
