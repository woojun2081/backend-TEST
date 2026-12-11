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

        // 1. DB에 먼저 저장 (저장 실패 시 예외 발생 -> 아래 MQ 발행은 실행되지 않음)
        val savedUser = userRepositoryPort.save(user)

        // 2. DB 저장 성공 후 RabbitMQ 이벤트 발행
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