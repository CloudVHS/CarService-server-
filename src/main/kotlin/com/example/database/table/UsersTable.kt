package com.example.database.table

import org.jetbrains.exposed.sql.Table

object UsersTable : Table("users") {
    val uid      = varchar("uid", 128)
    val name     = varchar("name", 100).default("")
    val age      = integer("age").default(0)
    val position = varchar("position", 100).default("")
    val address  = varchar("address", 200).default("")
    val darkTheme = bool("dark_theme").default(false)

    override val primaryKey = PrimaryKey(uid)
}