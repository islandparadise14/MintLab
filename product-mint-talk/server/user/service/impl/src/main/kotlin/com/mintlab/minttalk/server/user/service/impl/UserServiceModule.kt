package com.mintlab.minttalk.server.user.service.impl

import com.mintlab.coreinject.Module
import com.mintlab.coreinject.Provides
import com.mintlab.minttalk.server.user.service.api.UserService

@Module
interface UserServiceModule {
    @Provides
    fun bindUserService(impl: UserServiceImpl): UserService = impl
}
