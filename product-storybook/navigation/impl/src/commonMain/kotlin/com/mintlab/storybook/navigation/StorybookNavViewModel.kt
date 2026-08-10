package com.mintlab.storybook.navigation

import androidx.lifecycle.ViewModel
import com.mintlab.coreinject.InjectViewModel
import com.mintlab.storybook.navigation.api.NavEntryContributor

@InjectViewModel
class StorybookNavViewModel(val contributors: Set<NavEntryContributor>) : ViewModel()
