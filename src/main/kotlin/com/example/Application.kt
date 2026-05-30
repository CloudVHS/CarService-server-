package com.example

import com.example.database.DatabaseFactory
import com.example.routes.carRoutes

import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.plugins.contentnegotiation.*
import com.example.routes.serviceRoutes
import com.example.routes.userRoutes

fun main() {

    embeddedServer(
        Netty,
        port = 8080,
        module = Application::module
    ).start(wait = true)
}

fun Application.module() {

    DatabaseFactory.init()

    install(ContentNegotiation) {

        json()
    }
    routing {
        carRoutes()
        serviceRoutes()
        userRoutes()
    }
}