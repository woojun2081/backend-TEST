package com.example.demo.adapter.`in`.graphql

import com.example.demo.application.port.`in`.CreateUserCommand
import com.example.demo.application.port.`in`.UserUseCase
import com.example.demo.domain.User
import org.springframework.graphql.data.method.annotation.Argument
import org.springframework.graphql.data.method.annotation.MutationMapping
import org.springframework.graphql.data.method.annotation.QueryMapping
import org.springframework.stereotype.Controller

@Controller
class UserGraphqlController(
    private val userUseCase: UserUseCase
) {

    @MutationMapping
    fun createUser(
        @Argument name: String,
        @Argument email: String
    ): User {
        return userUseCase.createUser(CreateUserCommand(name = name, email = email))
    }

    @QueryMapping
    fun findUser(@Argument userId: String): User? {
        return userUseCase.findUser(userId)
    }

    @QueryMapping
    fun findAllUsers(): List<User> {
        return userUseCase.findAllUsers()
    }
}