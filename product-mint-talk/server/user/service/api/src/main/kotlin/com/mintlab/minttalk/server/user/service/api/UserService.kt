package com.mintlab.minttalk.server.user.service.api

import com.mintlab.minttalk.model.user.User

interface UserService {
    suspend fun getUsers(): List<User>
    suspend fun getUser(id: String): User?
}
