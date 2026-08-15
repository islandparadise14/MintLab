package com.mintlab.storybook.feature.detail.impl

import com.mintlab.coreinject.IntoSet
import com.mintlab.coreinject.Module
import com.mintlab.coreinject.Provides
import com.mintlab.storybook.navigation.impl.api.NavEntryContributor

@Module
interface StorybookDetailModule {
    @Provides
    @IntoSet
    fun bindDetailNavContributor(impl: DetailNavContributor): NavEntryContributor = impl
}
