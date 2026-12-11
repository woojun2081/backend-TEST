package com.example.demo.adapter.out.messaging

import com.example.demo.application.port.out.UserEventPublisherPort
import com.example.demo.domain.User
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.stereotype.Component

@Component
class UserRabbitPublisher(
    private val rabbitTemplate: RabbitTemplate
) : UserEventPublisherPort {

    override fun publishUserCreated(user: User) {
        val message = UserCreatedEventMessage.from(user)
        rabbitTemplate.convertAndSend(
            RabbitMqConfig.USER_EXCHANGE,
            RabbitMqConfig.USER_CREATED_ROUTING_KEY,
            message
        )
    }
}