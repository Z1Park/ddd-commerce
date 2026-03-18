package com.abear.windly.dddcommerce.domain.user

import com.abear.windly.dddcommerce.domain.user.model.User

interface UserRepository {

	fun findById(userId: Long): User?

	fun findByIdentifiedName(identifiedName: String): User?

	fun save(user: User): User
}