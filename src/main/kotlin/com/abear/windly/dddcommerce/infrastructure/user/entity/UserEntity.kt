package com.abear.windly.dddcommerce.infrastructure.user.entity

import com.abear.windly.dddcommerce.domain.user.model.Gender
import com.abear.windly.dddcommerce.domain.user.model.UserRole
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "ddd_user")
class UserEntity(
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	val id: Long,
	val name: String,
	@Column("identified_name")
	val identifiedName: String,
	val password: String,
	@Enumerated(EnumType.STRING)
	val gender: Gender,
	val role: UserRole,
)