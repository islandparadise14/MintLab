package com.mintlab.minttalk.server.auth.controller.impl

import com.mintlab.coreinject.IntoSet
import com.mintlab.coreinject.Module
import com.mintlab.coreinject.Provides
import com.mintlab.minttalk.server.core.Controller

@Module
interface AuthControllerModule {
    @Provides
    @IntoSet
    fun bindAuthController(impl: AuthController): Controller = impl
}
