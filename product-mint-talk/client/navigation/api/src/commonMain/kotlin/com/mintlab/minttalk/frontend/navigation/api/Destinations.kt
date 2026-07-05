package com.mintlab.minttalk.frontend.navigation.api

sealed class Destination {
    data object Home : Destination()
    data class ChatDetail(val chatId: String) : Destination()
}
