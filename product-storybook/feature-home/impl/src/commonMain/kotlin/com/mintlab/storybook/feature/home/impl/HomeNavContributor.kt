package com.mintlab.storybook.feature.home.impl

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.mintlab.storybook.navigation.impl.api.NavEntryContributor
import com.mintlab.storybook.navigation.impl.api.StorybookRoute
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass
import me.tatarka.inject.annotations.Inject

@Inject
class HomeNavContributor : NavEntryContributor {

    override val serializersModule: SerializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(StorybookRoute.Home::class)
        }
    }

    override fun EntryProviderScope<NavKey>.registerEntries(backStack: NavBackStack<NavKey>) {
        entry<StorybookRoute.Home> {
            HomeScreen(
                onNavigateToDetail = { name -> backStack.add(StorybookRoute.Detail(name)) },
            )
        }
    }
}
