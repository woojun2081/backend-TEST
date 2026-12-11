package com.example.demo.application.port.`in`

import com.example.demo.domain.User

data class CreateUserCommand(
    val name: String,
    val email: String
)

interface UserUseCase {
    fun createUser(command: CreateUserCommand): User
    fun findUser(userId: String): User?
    fun findAllUsers(): List<User>
}