package com.mintlab.minttalk.server.user.infrastructure.impl

import com.mintlab.minttalk.model.user.User
import com.mintlab.minttalk.server.user.infrastructure.api.UserRepository
import me.tatarka.inject.annotations.Inject

@Inject
class UserRepositoryImpl : UserRepository {
    private val users = listOf(
        User("1", "alice"),
        User("2", "bob"),
    )

    override suspend fun findAll(): List<User> = users
    override suspend fun findById(id: String): User? = users.find { it.id == id }
}
