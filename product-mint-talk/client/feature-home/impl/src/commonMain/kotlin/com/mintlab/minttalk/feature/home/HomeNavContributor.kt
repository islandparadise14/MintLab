package com.mintlab.minttalk.feature.home

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.mintlab.minttalk.frontend.navigation.api.MintTalkRoute
import com.mintlab.minttalk.frontend.navigation.api.NavEntryContributor
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass
import me.tatarka.inject.annotations.Inject

@Inject
class HomeNavContributor : NavEntryContributor {

    override val serializersModule: SerializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(MintTalkRoute.Home::class)
        }
    }

    override fun EntryProviderScope<NavKey>.registerEntries(backStack: NavBackStack<NavKey>) {
        entry<MintTalkRoute.Home> {
            HomeScreen(
                onNavigateToChatDetail = { chatId -> backStack.add(MintTalkRoute.ChatDetail(chatId)) },
            )
        }
    }
}
