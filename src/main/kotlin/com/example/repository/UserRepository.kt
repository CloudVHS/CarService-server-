package com.example.repository

import com.example.database.table.UsersTable
import com.example.model.UserDto
import org.jetbrains.exposed.sql.*
import org.jetbrains.exposed.sql.transactions.transaction

class UserRepository {

    fun getOrCreateUser(uid: String): UserDto = transaction {
        val existing = UsersTable
            .select { UsersTable.uid eq uid }
            .firstOrNull()

        if (existing == null) {
            UsersTable.insert {
                it[UsersTable.uid] = uid
            }
            UserDto(uid = uid)
        } else {
            UserDto(
                uid       = existing[UsersTable.uid],
                name      = existing[UsersTable.name],
                age       = existing[UsersTable.age],
                position  = existing[UsersTable.position],
                address   = existing[UsersTable.address],
                darkTheme = existing[UsersTable.darkTheme]
            )
        }
    }

    fun updateUser(user: UserDto): Unit = transaction {
        val exists = UsersTable
            .select { UsersTable.uid eq user.uid }
            .count() > 0

        if (exists) {
            UsersTable.update({ UsersTable.uid eq user.uid }) {
                it[name]      = user.name
                it[age]       = user.age
                it[position]  = user.position
                it[address]   = user.address
                it[darkTheme] = user.darkTheme
            }
        } else {
            UsersTable.insert {
                it[uid]       = user.uid
                it[name]      = user.name
                it[age]       = user.age
                it[position]  = user.position
                it[address]   = user.address
                it[darkTheme] = user.darkTheme
            }
        }
    }
}