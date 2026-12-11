package com.example.demo.application.port.out

import com.example.demo.domain.User

interface UserEventPublisherPort {
    fun publishUserCreated(user: User)
}