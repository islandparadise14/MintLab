package com.mintlab.minttalk.model.chat

import kotlinx.serialization.Serializable

@Serializable
data class Message(val id: String, val senderId: String, val content: String)
