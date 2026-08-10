package com.mintlab.minttalk.navigation

import androidx.lifecycle.ViewModel
import com.mintlab.coreinject.InjectViewModel
import com.mintlab.minttalk.frontend.navigation.api.NavEntryContributor

@InjectViewModel
class MintTalkNavViewModel(val contributors: Set<NavEntryContributor>) : ViewModel()
