package com.mintlab.minttalk.frontend.navigation.api

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.modules.SerializersModule

interface NavEntryContributor {
    val serializersModule: SerializersModule
    fun EntryProviderScope<NavKey>.registerEntries(backStack: NavBackStack<NavKey>)
}
