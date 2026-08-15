package com.mintlab.minttalk.server.app

import com.mintlab.coreinject.generated.AppComponent
import com.mintlab.coreinject.generated.create
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.application.install
import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import kotlin.with

fun main() {
    val component = AppComponent::class.create()
    embeddedServer(Netty, port = 8080, host = "0.0.0.0") {
        install(ContentNegotiation) { json() }
        component.controllers.forEach { controller ->
            with(controller) { install() }
        }
    }.start(wait = true)
}
