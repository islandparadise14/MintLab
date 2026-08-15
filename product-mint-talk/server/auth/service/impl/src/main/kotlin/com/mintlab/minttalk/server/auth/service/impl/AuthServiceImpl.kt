package com.mintlab.minttalk.server.auth.service.impl

import com.mintlab.minttalk.server.auth.infrastructure.api.AuthRepository
import com.mintlab.minttalk.server.auth.service.api.AuthService
import me.tatarka.inject.annotations.Inject

@Inject
class AuthServiceImpl(private val repository: AuthRepository) : AuthService {
    override suspend fun login(username: String, password: String): String? =
        repository.findTokenByCredentials(username, password)
}
