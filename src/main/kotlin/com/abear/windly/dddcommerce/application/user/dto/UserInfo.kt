package com.abear.windly.dddcommerce.application.user.dto

import com.abear.windly.dddcommerce.domain.user.model.Gender
import com.abear.windly.dddcommerce.domain.user.model.User
import com.abear.windly.dddcommerce.domain.user.model.UserRole

data class UserInfo(
	val name: String,
	val identifiedName: String,
	val gender: Gender,
	val role: UserRole,
) {

	companion object {
		fun from(user: User): UserInfo {
			return UserInfo(
				name = user.name,
				identifiedName = user.identifiedName,
				gender = user.gender,
				role = user.role,
			)
		}
	}
}
