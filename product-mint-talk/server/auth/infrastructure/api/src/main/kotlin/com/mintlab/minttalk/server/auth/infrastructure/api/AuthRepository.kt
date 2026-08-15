package com.mintlab.minttalk.server.auth.infrastructure.api

interface AuthRepository {
    suspend fun findTokenByCredentials(username: String, password: String): String?
}
