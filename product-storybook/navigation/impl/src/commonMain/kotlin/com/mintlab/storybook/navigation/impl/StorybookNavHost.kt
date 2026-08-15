package com.mintlab.storybook.navigation.impl

import androidx.compose.runtime.Composable
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.savedstate.serialization.SavedStateConfiguration
import com.mintlab.coreinject.injectViewModel
import com.mintlab.storybook.navigation.impl.api.StorybookRoute
import kotlinx.serialization.modules.SerializersModule

@Composable
fun StorybookNavHost() {
    val contributors = injectViewModel<StorybookNavViewModel>().contributors
    val backStack = rememberNavBackStack(
        configuration = SavedStateConfiguration {
            serializersModule = SerializersModule {
                contributors.forEach { include(it.serializersModule) }
            }
        },
        StorybookRoute.Home,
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
