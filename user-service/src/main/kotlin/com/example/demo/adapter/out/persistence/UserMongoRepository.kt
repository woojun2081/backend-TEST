package com.example.demo.adapter.out.persistence

import org.springframework.data.mongodb.repository.MongoRepository

interface UserMongoRepository : MongoRepository<UserDocument, String>