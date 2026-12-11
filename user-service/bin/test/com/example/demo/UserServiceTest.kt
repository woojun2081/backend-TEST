package com.example.demo

import com.example.demo.application.port.`in`.CreateUserCommand
import com.example.demo.application.port.out.UserEventPublisherPort
import com.example.demo.application.port.out.UserRepositoryPort
import com.example.demo.application.service.UserService
import com.example.demo.domain.User
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotNull
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Test

class UserServiceTest {

    private lateinit var fakeRepository: FakeUserRepository
    private lateinit var fakePublisher: FakeEventPublisher
    private lateinit var userService: UserService

    private class FakeUserRepository : UserRepositoryPort {
        private val store = mutableMapOf<String, User>()

        override fun save(user: User): User {
            store[user.userId] = user
            return user
        }

        override fun findById(userId: String): User? = store[userId]

        override fun findAll(): List<User> = store.values.toList()
    }

    private class FakeEventPublisher : UserEventPublisherPort {
        val publishedUsers = mutableListOf<User>()

        override fun publishUserCreated(user: User) {
            publishedUsers.add(user)
        }
    }

    @BeforeEach
    fun setUp() {
        fakeRepository = FakeUserRepository()
        fakePublisher = FakeEventPublisher()
        userService = UserService(fakeRepository, fakePublisher)
    }

    @Test
    @DisplayName("회원 생성 시 저장소 저장 및 생성 이벤트 발행이 정상 수행된다")
    fun createUserSuccess() {
        val command = CreateUserCommand(name = "홍길동", email = "hong@example.com")

        val result = userService.createUser(command)

        assertNotNull(result.userId)
        assertEquals("홍길동", result.name)
        assertEquals("hong@example.com", result.email)
        assertEquals(result, fakeRepository.findById(result.userId))
        assertEquals(1, fakePublisher.publishedUsers.size)
        assertEquals(result, fakePublisher.publishedUsers.first())
    }

    @Test
    @DisplayName("존재하는 userId로 단건 조회 시 해당 회원 정보를 반환한다")
    fun findUserSuccess() {
        val saved = userService.createUser(CreateUserCommand(name = "김철수", email = "kim@example.com"))

        val found = userService.findUser(saved.userId)

        assertNotNull(found)
        assertEquals("김철수", found?.name)
        assertEquals("kim@example.com", found?.email)
    }

    @Test
    @DisplayName("존재하지 않는 userId로 단건 조회 시 null을 반환한다")
    fun findUserNotFound() {
        val found = userService.findUser("non-existent-id")

        assertNull(found)
    }

    @Test
    @DisplayName("전체 회원 목록 조회 시 저장된 모든 회원 리스트를 반환한다")
    fun findAllUsersSuccess() {
        userService.createUser(CreateUserCommand(name = "홍길동", email = "hong@example.com"))
        userService.createUser(CreateUserCommand(name = "이영희", email = "lee@example.com"))

        val allUsers = userService.findAllUsers()

        assertEquals(2, allUsers.size)
    }
}