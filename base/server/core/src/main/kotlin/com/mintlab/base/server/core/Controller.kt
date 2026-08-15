package com.mintlab.base.server.core

import io.ktor.server.application.Application

interface Controller {
    fun Application.install()
}
