package com.example.demo.application.service

import com.example.demo.application.port.`in`.CreateUserCommand
import com.example.demo.application.port.`in`.UserUseCase
import com.example.demo.application.port.out.UserEventPublisherPort
import com.example.demo.application.port.out.UserRepositoryPort
import com.example.demo.domain.User
import org.springframework.stereotype.Service

@Service
class UserService(
    private val userRepositoryPort: UserRepositoryPort,
    private val userEventPublisherPort: UserEventPublisherPort
) : UserUseCase {

    override fun createUser(command: CreateUserCommand): User {
        val user = User(
            name = command.name,
            email = command.email
        )

        val savedUser = userRepositoryPort.save(user)
        userEventPublisherPort.publishUserCreated(savedUser)

        return savedUser
    }

    override fun findUser(userId: String): User? {
        return userRepositoryPort.findById(userId)
    }

    override fun findAllUsers(): List<User> {
        return userRepositoryPort.findAll()
    }
}