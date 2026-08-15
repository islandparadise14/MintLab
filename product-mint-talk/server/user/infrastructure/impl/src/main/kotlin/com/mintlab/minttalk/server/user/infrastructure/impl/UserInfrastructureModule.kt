package com.mintlab.minttalk.server.user.infrastructure.impl

import com.mintlab.coreinject.Module
import com.mintlab.coreinject.Provides
import com.mintlab.minttalk.server.user.infrastructure.api.UserRepository

@Module
interface UserInfrastructureModule {
    @Provides
    fun bindUserRepository(impl: UserRepositoryImpl): UserRepository = impl
}
