package com.mintlab.minttalk.server.core

import io.ktor.server.application.Application

interface Controller {
    fun Application.install()
}
