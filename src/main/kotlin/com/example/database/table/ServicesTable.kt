package com.example.database.table

import org.jetbrains.exposed.sql.Table

object ServicesTable : Table("services") {

    val id =
        integer("id").autoIncrement()

    val carId =
        integer("car_id")

    val title =
        varchar("title", 100)

    val serviceDate =
        varchar("service_date", 50)

    val mileage =
        integer("mileage")

    val price =
        integer("price")

    val comment =
        varchar("comment", 255)

    override val primaryKey =
        PrimaryKey(id)
}