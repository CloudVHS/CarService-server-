package com.example.security

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import java.util.*

object JwtService {

    private const val secret = "secret"

    fun generateToken(
        userId: String
    ): String {

        return JWT.create()
            .withAudience("carservice_users")
            .withIssuer("carservice")
            .withClaim("userId", userId)
            .withExpiresAt(
                Date(System.currentTimeMillis() + 600000)
            )
            .sign(
                Algorithm.HMAC256(secret)
            )
    }
}