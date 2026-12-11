package com.example.demo.domain

data class UserNotification(
    val eventId: String,
    val userId: String,
    val name: String,
    val email: String
)