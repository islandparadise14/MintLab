package com.mintlab.minttalk.server.auth.service.impl

import com.mintlab.coreinject.Module
import com.mintlab.coreinject.Provides
import com.mintlab.minttalk.server.auth.service.api.AuthService

@Module
interface AuthServiceModule {
    @Provides
    fun bindAuthService(impl: AuthServiceImpl): AuthService = impl
}
