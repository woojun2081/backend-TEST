package com.example.demo.application.service

import com.example.demo.application.port.`in`.SendNotificationUseCase
import com.example.demo.domain.UserNotification
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class NotificationService : SendNotificationUseCase {

    private val logger = LoggerFactory.getLogger(javaClass)

    override fun sendWelcomeNotification(notification: UserNotification) {
        logger.info(
            "이메일 발송 완료 -> 수신자: {} ({}), userId: {}, eventId: {}",
            notification.name,
            notification.email,
            notification.userId,
            notification.eventId
        )
    }
}