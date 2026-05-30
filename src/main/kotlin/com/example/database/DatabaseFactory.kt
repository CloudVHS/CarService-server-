package com.example.database

import com.example.database.table.CarsTable
import com.example.database.table.UsersTable
import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import org.jetbrains.exposed.sql.Database
import org.jetbrains.exposed.sql.SchemaUtils
import org.jetbrains.exposed.sql.transactions.transaction

object DatabaseFactory {

    fun init() {

        println("DATABASE INIT START")

        val config = HikariConfig().apply {

            jdbcUrl =
                "jdbc:postgresql://localhost:5432/carservice"

            driverClassName =
                "org.postgresql.Driver"

            username =
                "savelijgorkov"

            password = ""

            maximumPoolSize = 3
        }

        val dataSource =
            HikariDataSource(config)

        Database.connect(dataSource)

        transaction {
            SchemaUtils.createMissingTablesAndColumns(
                CarsTable,
                UsersTable
            )
        }

        println("DATABASE CONNECTED")
    }
}