package com.mintlab.minttalk.server.auth.service.api

interface AuthService {
    suspend fun login(username: String, password: String): String?
}
