package com.mintlab.minttalk.frontend.navigation.api

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface MintTalkRoute : NavKey {
    @Serializable
    data object Home : MintTalkRoute

    @Serializable
    data class ChatDetail(val chatId: String) : MintTalkRoute
}
