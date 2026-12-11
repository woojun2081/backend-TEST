package com.example.demo

import com.example.demo.adapter.`in`.messaging.EventMetadataDto
import com.example.demo.adapter.`in`.messaging.UserCreatedConsumer
import com.example.demo.adapter.`in`.messaging.UserCreatedEventDto
import com.example.demo.adapter.`in`.messaging.UserCreatedPayloadDto
import com.example.demo.application.port.`in`.SendNotificationUseCase
import com.example.demo.domain.UserNotification
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

class UserCreatedConsumerTest {

    private lateinit var fakeUseCase: FakeSendNotificationUseCase
    private lateinit var userCreatedConsumer: UserCreatedConsumer

    private class FakeSendNotificationUseCase : SendNotificationUseCase {
        val receivedNotifications = mutableListOf<UserNotification>()

        override fun sendWelcomeNotification(notification: UserNotification) {
            receivedNotifications.add(notification)
        }
    }

    @BeforeEach
    fun setUp() {
        fakeUseCase = FakeSendNotificationUseCase()
        userCreatedConsumer = UserCreatedConsumer(fakeUseCase)
    }

    @Test
    @DisplayName("RabbitMQ 이벤트 수신 시 도메인 객체로 변환하여 환영 알림 유스케이스를 호출한다")
    fun handleUserCreatedSuccess() {
        val eventDto = UserCreatedEventDto(
            metadata = EventMetadataDto(
                eventId = "evt-001",
                eventType = "USER_CREATED",
                version = "v1",
                timestamp = "2026-12-11T17:00:00Z"
            ),
            payload = UserCreatedPayloadDto(
                userId = "user-001",
                name = "홍길동",
                email = "hong@example.com"
            )
        )

        userCreatedConsumer.handleUserCreated(eventDto)

        assertEquals(1, fakeUseCase.receivedNotifications.size)
        val received = fakeUseCase.receivedNotifications.first()
        assertEquals("evt-001", received.eventId)
        assertEquals("user-001", received.userId)
        assertEquals("홍길동", received.name)
        assertEquals("hong@example.com", received.email)
    }
}