package com.example.demo.adapter.out.persistence

import com.example.demo.domain.User
import org.springframework.data.annotation.Id
import org.springframework.data.mongodb.core.mapping.Document

@Document(collection = "users")
data class UserDocument(
    @Id
    val userId: String,
    val name: String,
    val email: String
) {
    fun toDomain(): User = User(
        userId = userId,
        name = name,
        email = email
    )

    companion object {
        fun from(user: User): UserDocument = UserDocument(
            userId = user.userId,
            name = user.name,
            email = user.email
        )
    }
}