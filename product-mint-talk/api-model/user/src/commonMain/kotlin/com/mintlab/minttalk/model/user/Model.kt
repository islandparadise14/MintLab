package com.mintlab.minttalk.model.user

import kotlinx.serialization.Serializable

@Serializable
data class User(val id: String, val username: String)
