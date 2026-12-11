package com.example.demo.application.port.out

import com.example.demo.domain.User

interface UserRepositoryPort {
    fun save(user: User): User
    fun findById(userId: String): User?
    fun findAll(): List<User>
}