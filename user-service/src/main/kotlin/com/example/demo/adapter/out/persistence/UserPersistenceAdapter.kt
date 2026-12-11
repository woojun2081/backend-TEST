package com.example.demo.adapter.out.persistence

import com.example.demo.application.port.out.UserRepositoryPort
import com.example.demo.domain.User
import org.springframework.stereotype.Component

@Component
class UserPersistenceAdapter(
    private val userMongoRepository: UserMongoRepository
) : UserRepositoryPort {

    override fun save(user: User): User {
        val saved = userMongoRepository.save(UserDocument.from(user))
        return saved.toDomain()
    }

    override fun findById(userId: String): User? {
        return userMongoRepository.findById(userId)
            .map { it.toDomain() }
            .orElse(null)
    }

    override fun findAll(): List<User> {
        return userMongoRepository.findAll().map { it.toDomain() }
    }
}