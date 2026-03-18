package com.abear.windly.dddcommerce.application.user

import com.abear.windly.dddcommerce.application.user.dto.UserInfo
import com.abear.windly.dddcommerce.application.user.dto.UserUpdateCommand
import com.abear.windly.dddcommerce.domain.user.model.Gender
import com.abear.windly.dddcommerce.domain.user.model.User
import com.abear.windly.dddcommerce.domain.user.UserRepository
import org.springframework.stereotype.Service

@Service
class UserService(
	private val userRepository: UserRepository,
) {

	fun signUp(
		name: String,
		userId: String,
		password: String,
		gender: Gender,
	) {
		val user = User.create(
			name = name,
			identifiedName = userId,
			password = password,
			gender = gender,
		)
		userRepository.save(user)
	}

	fun login(
		identifiedName: String,
		password: String,
	) {
		val user = userRepository.findByIdentifiedName(identifiedName)
			?: throw IllegalArgumentException("없는 유저 아이디입니다.")

		user.verifyPassword(password)

		// 대충 JWT 토큰 발급 로직...
	}

	fun getUserInfo(userId: Long): UserInfo {
		val user = userRepository.findById(userId)
			?: throw IllegalArgumentException("없는 유저 아이디입니다.")
		return UserInfo.from(user)
	}

	fun updateUserInfo(command: UserUpdateCommand) {
		val user = userRepository.findById(command.userId)
			?: throw IllegalArgumentException("없는 유저 아이디입니다.")

		user.update(
			command.name,
			command.password,
			command.gender,
		)
		userRepository.save(user)
	}
}