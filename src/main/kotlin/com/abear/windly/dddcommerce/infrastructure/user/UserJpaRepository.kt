package com.abear.windly.dddcommerce.infrastructure.user

import com.abear.windly.dddcommerce.infrastructure.user.entity.UserEntity
import org.springframework.data.jpa.repository.JpaRepository

interface UserJpaRepository: JpaRepository<UserEntity, Long> {

	fun findByIdentifiedName(identifiedName: String): UserEntity?
}