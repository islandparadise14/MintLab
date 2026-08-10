package com.mintlab.minttalk.navigation

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.mintlab.coreinject.injectViewModel
import com.mintlab.minttalk.frontend.navigation.api.MintTalkRoute
import kotlinx.serialization.modules.SerializersModule

@Composable
fun MintTalkNavHost() {
    val contributors = injectViewModel<MintTalkNavViewModel>().contributors
    val backStack = rememberNavBackStack(
        configuration = SavedStateConfiguration {
            serializersModule = SerializersModule {
                contributors.forEach { include(it.serializersModule) }
            }
        },
        MintTalkRoute.Home,
    )
    NavDisplay(
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryProvider = entryProvider {
            contributors.forEach { contributor ->
                with(contributor) { registerEntries(backStack) }
            }
        },
    )
}
