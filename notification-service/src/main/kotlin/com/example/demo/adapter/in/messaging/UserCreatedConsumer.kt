package com.example.demo.adapter.`in`.messaging

import com.example.demo.application.port.`in`.SendNotificationUseCase
import com.example.demo.domain.UserNotification
import org.slf4j.LoggerFactory
import org.springframework.amqp.rabbit.annotation.RabbitListener
import org.springframework.stereotype.Component

data class EventMetadataDto(
    val eventId: String = "",
    val eventType: String = "",
    val version: String = "",
    val timestamp: String = ""
)

data class UserCreatedPayloadDto(
    val userId: String = "",
    val name: String = "",
    val email: String = ""
)

data class UserCreatedEventDto(
    val metadata: EventMetadataDto = EventMetadataDto(),
    val payload: UserCreatedPayloadDto = UserCreatedPayloadDto()
)

@Component
class UserCreatedConsumer(
    private val sendNotificationUseCase: SendNotificationUseCase
) {
    private val logger = LoggerFactory.getLogger(javaClass)

    @RabbitListener(queues = [RabbitMqConsumerConfig.NOTIFICATION_USER_CREATED_QUEUE])
    fun handleUserCreated(event: UserCreatedEventDto) {
        logger.info("RabbitMQ 메시지 수신 [type={}, version={}]", event.metadata.eventType, event.metadata.version)

        val notification = UserNotification(
            eventId = event.metadata.eventId,
            userId = event.payload.userId,
            name = event.payload.name,
            email = event.payload.email
        )
        sendNotificationUseCase.sendWelcomeNotification(notification)
    }
}