package com.example.database.table

import org.jetbrains.exposed.sql.Table

object CarsTable : Table("cars") {
    val id        = integer("id").autoIncrement()
    val ownerId   = varchar("owner_id", 128).default("")
    val brand     = varchar("brand", 50)
    val model     = varchar("model", 50)
    val year      = integer("year")
    val mileage   = integer("mileage")
    val works     = text("works").default("")
    val doneWorks = text("done_works").default("")
    val comment   = varchar("comment", 500).default("")
    val isReady   = bool("is_ready").default(false)

    override val primaryKey = PrimaryKey(id)
}