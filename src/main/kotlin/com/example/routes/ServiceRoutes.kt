package com.example.routes

import com.example.model.ServiceDto
import com.example.repository.ServiceRepository

import io.ktor.http.*
import io.ktor.server.application.call
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.serviceRoutes() {

    val repository =
        ServiceRepository()

    route("/services") {

        get("/{carId}") {

            val carId =
                call.parameters["carId"]
                    ?.toIntOrNull()

            if (carId == null) {

                call.respond(
                    HttpStatusCode.BadRequest
                )

                return@get
            }

            call.respond(

                repository.getServices(
                    carId
                )
            )
        }

        post {

            val service =
                call.receive<ServiceDto>()

            repository.addService(
                service
            )

            call.respond(
                HttpStatusCode.Created
            )
        }
    }
}