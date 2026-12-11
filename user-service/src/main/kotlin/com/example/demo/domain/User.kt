package com.example.demo.domain

import java.util.UUID

data class User(
    val userId: String = UUID.randomUUID().toString(),
    val name: String,
    val email: String
) {
    init {
        require(name.isNotBlank()) { "이름은 비어 있을 수 없습니다." }
        require(email.isNotBlank() && email.contains("@")) { "올바른 이메일 형식이 아닙니다." }
    }
}