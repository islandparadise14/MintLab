package com.mintlab.minttalk.client.feature.chatdetail.impl

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavBackStack
import androidx.navigation3.runtime.NavKey
import com.mintlab.minttalk.client.navigation.api.MintTalkRoute
import com.mintlab.minttalk.client.navigation.api.NavEntryContributor
import kotlinx.serialization.modules.SerializersModule
import kotlinx.serialization.modules.polymorphic
import kotlinx.serialization.modules.subclass
import me.tatarka.inject.annotations.Inject

@Inject
class ChatDetailNavContributor : NavEntryContributor {

    override val serializersModule: SerializersModule = SerializersModule {
        polymorphic(NavKey::class) {
            subclass(MintTalkRoute.ChatDetail::class)
        }
    }

    override fun EntryProviderScope<NavKey>.registerEntries(backStack: NavBackStack<NavKey>) {
        entry<MintTalkRoute.ChatDetail> { route ->
            ChatDetailScreen(
                chatId = route.chatId,
                onBack = { backStack.removeLastOrNull() },
            )
        }
    }
}
