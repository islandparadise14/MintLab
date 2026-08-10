package com.mintlab.minttalk.server.user.controller.impl

import com.mintlab.coreinject.IntoSet
import com.mintlab.coreinject.Module
import com.mintlab.coreinject.Provides
import com.mintlab.minttalk.server.core.Controller

@Module
interface UserControllerModule {
    @Provides
    @IntoSet
    fun bindUserController(impl: UserController): Controller = impl
}
