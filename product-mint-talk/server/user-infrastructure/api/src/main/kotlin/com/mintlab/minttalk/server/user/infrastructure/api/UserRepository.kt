package com.mintlab.minttalk.server.user.infrastructure.api

import com.mintlab.minttalk.model.user.User

interface UserRepository {
    suspend fun findAll(): List<User>
    suspend fun findById(id: String): User?
}
