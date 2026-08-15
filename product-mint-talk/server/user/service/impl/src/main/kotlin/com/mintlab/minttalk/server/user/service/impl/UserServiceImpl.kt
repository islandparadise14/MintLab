package com.mintlab.minttalk.server.user.service.impl

import com.mintlab.minttalk.model.user.User
import com.mintlab.minttalk.server.user.infrastructure.api.UserRepository
import com.mintlab.minttalk.server.user.service.api.UserService
import me.tatarka.inject.annotations.Inject

@Inject
class UserServiceImpl(private val repository: UserRepository) : UserService {
    override suspend fun getUsers(): List<User> = repository.findAll()
    override suspend fun getUser(id: String): User? = repository.findById(id)
}
