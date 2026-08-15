package com.mintlab.storybook.navigation.impl

import androidx.lifecycle.ViewModel
import com.mintlab.coreinject.InjectViewModel
import com.mintlab.storybook.navigation.impl.api.NavEntryContributor

@InjectViewModel
class StorybookNavViewModel(val contributors: Set<NavEntryContributor>) : ViewModel()
