package com.abear.windly.dddcommerce.infrastructure.user

import com.abear.windly.dddcommerce.domain.user.model.User
import com.abear.windly.dddcommerce.domain.user.UserRepository
import com.abear.windly.dddcommerce.infrastructure.user.entity.UserEntity
import org.springframework.data.repository.findByIdOrNull
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional

@Repository
class UserRepositoryImpl(
	private val userRepository: UserJpaRepository,
): UserRepository {

	override fun findById(userId: Long): User? {
		return userRepository.findByIdOrNull(userId)?.toModel()
	}

	override fun findByIdentifiedName(identifiedName: String): User? {
		return userRepository.findByIdentifiedName(identifiedName)?.toModel()
	}

	@Transactional
	override fun save(user: User): User {
		val entity = user.toEntity()
		return userRepository.save(entity).toModel()
	}
}

private fun UserEntity.toModel(): User {
	return User.reconstitute(
		id = id,
		name = name,
		identifiedName = identifiedName,
		password = password,
		gender = gender,
		role = role,
	)
}

private fun User.toEntity(): UserEntity {
	return UserEntity(
		id = this.id,
		name = this.name,
		identifiedName = this.identifiedName,
		password = this.password,
		gender = this.gender,
		role = this.role,
	)
}