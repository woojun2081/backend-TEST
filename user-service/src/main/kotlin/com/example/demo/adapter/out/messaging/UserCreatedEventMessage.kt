package com.example.demo.adapter.out.messaging

import com.example.demo.domain.User
import java.time.Instant
import java.util.UUID

data class EventMetadata(
    val eventId: String = UUID.randomUUID().toString(),
    val eventType: String = "USER_CREATED",
    val version: String = "v1",
    val timestamp: String = Instant.now().toString()
)

data class UserCreatedPayload(
    val userId: String,
    val name: String,
    val email: String
)

data class UserCreatedEventMessage(
    val metadata: EventMetadata = EventMetadata(),
    val payload: UserCreatedPayload
) {
    companion object {
        fun from(user: User): UserCreatedEventMessage = UserCreatedEventMessage(
            payload = UserCreatedPayload(
                userId = user.userId,
                name = user.name,
                email = user.email
            )
        )
    }
}