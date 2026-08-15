package com.mintlab.minttalk.server.auth.infrastructure.impl

import com.mintlab.coreinject.Module
import com.mintlab.coreinject.Provides
import com.mintlab.minttalk.server.auth.infrastructure.api.AuthRepository

@Module
interface AuthInfrastructureModule {
    @Provides
    fun bindAuthRepository(impl: AuthRepositoryImpl): AuthRepository = impl
}
