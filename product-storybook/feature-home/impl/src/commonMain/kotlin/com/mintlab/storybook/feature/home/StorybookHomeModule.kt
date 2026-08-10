package com.mintlab.storybook.feature.home

import com.mintlab.coreinject.IntoSet
import com.mintlab.coreinject.Module
import com.mintlab.coreinject.Provides
import com.mintlab.storybook.navigation.api.NavEntryContributor

@Module
interface StorybookHomeModule {
    @Provides
    @IntoSet
    fun bindHomeNavContributor(impl: HomeNavContributor): NavEntryContributor = impl
}
