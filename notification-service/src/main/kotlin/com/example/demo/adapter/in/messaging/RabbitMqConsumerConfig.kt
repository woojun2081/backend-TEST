package com.example.demo.adapter.`in`.messaging

import org.springframework.amqp.core.Binding
import org.springframework.amqp.core.BindingBuilder
import org.springframework.amqp.core.Queue
import org.springframework.amqp.core.TopicExchange
import org.springframework.amqp.support.converter.DefaultJackson2JavaTypeMapper
import org.springframework.amqp.support.converter.Jackson2JavaTypeMapper
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter
import org.springframework.amqp.support.converter.MessageConverter
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class RabbitMqConsumerConfig {

    companion object {
        const val USER_EXCHANGE = "user.events.exchange"
        const val NOTIFICATION_USER_CREATED_QUEUE = "notification.user.created.queue"
        const val USER_CREATED_ROUTING_KEY = "user.created.v1"
    }

    @Bean
    fun userExchange(): TopicExchange = TopicExchange(USER_EXCHANGE)

    @Bean
    fun notificationUserCreatedQueue(): Queue = Queue(NOTIFICATION_USER_CREATED_QUEUE, true)

    @Bean
    fun bindingUserCreated(
        notificationUserCreatedQueue: Queue,
        userExchange: TopicExchange
    ): Binding {
        return BindingBuilder
            .bind(notificationUserCreatedQueue)
            .to(userExchange)
            .with(USER_CREATED_ROUTING_KEY)
    }

    @Bean
    fun jsonMessageConverter(): MessageConverter {
        val converter = Jackson2JsonMessageConverter()
        val typeMapper = DefaultJackson2JavaTypeMapper().apply {
            typePrecedence = Jackson2JavaTypeMapper.TypePrecedence.INFERRED
        }
        converter.setJavaTypeMapper(typeMapper)
        return converter
    }
}