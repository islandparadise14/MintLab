package com.mintlab.minttalk.server.auth.infrastructure.impl

import com.mintlab.minttalk.server.auth.infrastructure.api.AuthRepository
import me.tatarka.inject.annotations.Inject

@Inject
class AuthRepositoryImpl : AuthRepository {
    override suspend fun findTokenByCredentials(username: String, password: String): String? {
        if (username == "admin" && password == "password") return "mock-token"
        return null
    }
}
