package com.mintlab.storybook.feature.detail

import com.mintlab.coreinject.IntoSet
import com.mintlab.coreinject.Module
import com.mintlab.coreinject.Provides
import com.mintlab.storybook.navigation.api.NavEntryContributor

@Module
interface StorybookDetailModule {
    @Provides
    @IntoSet
    fun bindDetailNavContributor(impl: DetailNavContributor): NavEntryContributor = impl
}
