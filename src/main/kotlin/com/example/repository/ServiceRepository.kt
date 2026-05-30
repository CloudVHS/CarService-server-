package com.example.repository

import com.example.database.table.ServicesTable
import com.example.model.ServiceDto

import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction
import org.jetbrains.exposed.sql.select

class ServiceRepository {

    fun getServices(
        carId: Int
    ): List<ServiceDto> {

        return transaction {

            ServicesTable.select {

                ServicesTable.carId eq carId
            }
                .map {

                    ServiceDto(

                        id =
                            it[ServicesTable.id],

                        carId =
                            it[ServicesTable.carId],

                        title =
                            it[ServicesTable.title],

                        serviceDate =
                            it[ServicesTable.serviceDate],

                        mileage =
                            it[ServicesTable.mileage],

                        price =
                            it[ServicesTable.price],

                        comment =
                            it[ServicesTable.comment]
                    )
                }
        }
    }

    fun addService(
        service: ServiceDto
    ) {

        transaction {

            ServicesTable.insert {

                it[carId] =
                    service.carId

                it[title] =
                    service.title

                it[serviceDate] =
                    service.serviceDate

                it[mileage] =
                    service.mileage

                it[price] =
                    service.price

                it[comment] =
                    service.comment
            }
        }
    }
}