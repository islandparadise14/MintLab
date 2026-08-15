package com.mintlab.storybook.feature.detail.impl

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
class DetailNavContributor : NavEntryContributor {

    override val serializersModule: SerializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(StorybookRoute.Detail::class)
        }
    }

    override fun EntryProviderScope<NavKey>.registerEntries(backStack: NavBackStack<NavKey>) {
        entry<StorybookRoute.Detail> { route ->
            DetailScreen(
                itemName = route.itemName,
                onBack = { backStack.removeLastOrNull() },
            )
        }
    }
}
