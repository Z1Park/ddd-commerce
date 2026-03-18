package com.abear.windly.dddcommerce.application.user.dto

import com.abear.windly.dddcommerce.domain.user.model.Gender

data class UserUpdateCommand(
	val userId: Long,
	val name: String,
	val password: String,
	val gender: Gender,
)
