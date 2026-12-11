package com.example.demo.application.port.`in`

import com.example.demo.domain.UserNotification

interface SendNotificationUseCase {
    fun sendWelcomeNotification(notification: UserNotification)
}