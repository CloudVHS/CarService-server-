package com.example.repository

import com.example.database.table.CarsTable
import com.example.model.CarDto
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.SqlExpressionBuilder.eq
import org.jetbrains.exposed.sql.transactions.transaction

class CarRepository {

    fun getCars(ownerId: String): List<CarDto> = transaction {
        CarsTable.select { CarsTable.ownerId eq ownerId }.map { it.toCarDto() }
    }

    fun addCar(car: CarDto): Int = transaction {
        CarsTable.insert {
            it[ownerId]   = car.ownerId
            it[brand]     = car.brand
            it[model]     = car.model
            it[year]      = car.year
            it[mileage]   = car.mileage
            it[works]     = car.works
            it[doneWorks] = car.doneWorks
            it[comment]   = car.comment
            it[isReady]   = car.isReady
        }[CarsTable.id]
    }

    fun updateCar(car: CarDto): Unit = transaction {
        CarsTable.update({ CarsTable.id eq car.id }) {
            it[doneWorks] = car.doneWorks
            it[isReady]   = car.isReady
        }
    }

    fun deleteCar(id: Int): Unit = transaction {
        CarsTable.deleteWhere { CarsTable.id eq id }
    }

    private fun ResultRow.toCarDto() = CarDto(
        id        = this[CarsTable.id],
        ownerId   = this[CarsTable.ownerId],
        brand     = this[CarsTable.brand],
        model     = this[CarsTable.model],
        year      = this[CarsTable.year],
        mileage   = this[CarsTable.mileage],
        works     = this[CarsTable.works],
        doneWorks = this[CarsTable.doneWorks],
        comment   = this[CarsTable.comment],
        isReady   = this[CarsTable.isReady]
    )
}