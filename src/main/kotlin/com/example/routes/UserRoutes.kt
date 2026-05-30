package com.example.routes

import com.example.model.UserDto
import com.example.repository.UserRepository
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.userRoutes() {

    val repository = UserRepository()

    route("/users") {

        get("/{uid}") {
            val uid = call.parameters["uid"]
                ?: return@get call.respond(HttpStatusCode.BadRequest)

            val user = repository.getOrCreateUser(uid)
            call.respond(user)
        }

        post {
            val user = call.receive<UserDto>()
            repository.updateUser(user)
            call.respond(HttpStatusCode.OK)
        }
    }
}