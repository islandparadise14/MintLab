package com.mintlab.minttalk.client.navigation.impl

import androidx.lifecycle.ViewModel
import com.mintlab.coreinject.InjectViewModel
import com.mintlab.minttalk.client.navigation.api.NavEntryContributor

@InjectViewModel
class MintTalkNavViewModel(val contributors: Set<NavEntryContributor>) : ViewModel()
