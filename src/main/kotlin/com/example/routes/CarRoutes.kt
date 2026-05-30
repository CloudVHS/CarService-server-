package com.example.routes

import com.example.model.CarDto
import com.example.repository.CarRepository
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.carRoutes() {

    val repository = CarRepository()

    route("/cars") {

        get {
            val ownerId = call.request.queryParameters["ownerId"] ?: ""
            call.respond(repository.getCars(ownerId))
        }

        post {
            val car = call.receive<CarDto>()
            val id = repository.addCar(car)
            call.respond(HttpStatusCode.Created, mapOf("id" to id))
        }

        put {
            val car = call.receive<CarDto>()
            repository.updateCar(car)
            call.respond(HttpStatusCode.OK)
        }

        delete("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
                ?: return@delete call.respond(HttpStatusCode.BadRequest)
            repository.deleteCar(id)
            call.respond(HttpStatusCode.OK)
        }
    }
}